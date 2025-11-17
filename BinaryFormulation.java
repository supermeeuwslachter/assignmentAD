// in this class, we create a binary formulation object for a given knapsack instance
// import gurobi solver
import com.gurobi.gurobi.GRB;
import com.gurobi.gurobi.GRBEnv;
import com.gurobi.gurobi.GRBException;
import com.gurobi.gurobi.GRBLinExpr;
import com.gurobi.gurobi.GRBModel;
import com.gurobi.gurobi.GRBVar;

import java.util.List;

public class BinaryFormulation {
    private int n;
    private int C;
    private double[] weights;
    private double[] values;

    private GRBModel model;

    public BinaryFormulation(readData.KnapsackInstance instance) {
        this.n = instance.getNumItems();
        this.C = instance.getCapacity();
        this.values = new double[n];
        for (int i = 0; i < n; i++) {
            this.values[i] = instance.getValues().get(i);
        }

        this.weights = new double[n];
        for (int i = 0; i < n; i++) {
            this.weights[i] = instance.getWeights().get(i);
        }
    }

    public void createModel() throws GRBException {
        // here we create the binary formulation model with Gurobi solver
        GRBEnv env = new GRBEnv();

        env.start();

        this.model = new GRBModel(env);

        // binary variables
        GRBVar[] x = model.addVars(null, null, null, null, n, GRB.BINARY);


        GRBLinExpr obj = new GRBLinExpr();

        for (int i = 0; i < n; i++) {
            obj.addTerms(this.values, x);
        }
        model.setObjective(obj, GRB.MAXIMIZE);

        GRBLinExpr constraintCapacity = new GRBLinExpr();
        for (int i = 0; i < n; i++) {
            constraintCapacity.addTerms(this.weights, x);
        }
        model.addConstr(constraintCapacity, GRB.LESS_EQUAL, C, "capacity_constraint");

        // set a timer of 15 minutes
        model.getEnv().set(GRB.DoubleParam.TimeLimit, 900);
    }

    public void solveModel() throws GRBException {
        this.model.optimize();
    }
}
