import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
public class readData {

    public static class KnapsackInstance {
        int itemCount;
        int capacity;
        List<Integer> values;
        List<Integer> weights;

        public KnapsackInstance(int itemCount, int capacity,
                                List<Integer> values, List<Integer> weights) {
            this.itemCount = itemCount;
            this.capacity = capacity;
            this.values = values;
            this.weights = weights;
        }

        public int getNumItems() {
            return itemCount;
        }

        public int getCapacity() {
            return capacity;
        }

        public List<Integer> getValues() {
            return values;
        }

        public List<Integer> getWeights() {
            return weights;
        }
    }

    public static KnapsackInstance read(String path) throws IOException {
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {

            // --- Line 1: itemCount and capacity ---
            String[] header = br.readLine().trim().split("\\s+");
            int itemCount = Integer.parseInt(header[0]);
            int capacity  = Integer.parseInt(header[1]);

            // --- Line 2: values ---
            String[] valueTokens = br.readLine().trim().split("\\s+");
            if (valueTokens.length != itemCount)
                throw new IOException("Expected " + itemCount +
                        " values, but found " + valueTokens.length);

            List<Integer> values = new ArrayList<>(itemCount);
            for (String t : valueTokens) {
                values.add(Integer.parseInt(t));
            }

            // --- Line 3: weights ---
            String[] weightTokens = br.readLine().trim().split("\\s+");
            if (weightTokens.length != itemCount)
                throw new IOException("Expected " + itemCount +
                        " weights, but found " + weightTokens.length);

            List<Integer> weights = new ArrayList<>(itemCount);
            for (String t : weightTokens) {
                weights.add(Integer.parseInt(t));
            }

            return new KnapsackInstance(itemCount, capacity, values, weights);
        }
    }

    public static void main(String[] args) {
        try {
            KnapsackInstance inst = read("instance.txt");

            System.out.println("Items:    " + inst.itemCount);
            System.out.println("Capacity: " + inst.capacity);
            System.out.println("First value:  " + inst.values.get(0));
            System.out.println("First weight: " + inst.weights.get(0));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
