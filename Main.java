import java.util.List;
public class Main {
    public static void main(String[] args) {
        // read the instancen from a the 10 files
        String file1 = "C:/Users/rpjan/OneDrive - Erasmus University Rotterdam/A Algorithm Design/Assignment 1/instances/instance1.txt";
        String file2 = "C:/Users/rpjan/OneDrive - Erasmus University Rotterdam/A Algorithm Design/Assignment 1/instances/instance2.txt";
        String file3 = "C:/Users/rpjan/OneDrive - Erasmus University Rotterdam/A Algorithm Design/Assignment 1/instances/instance3.txt";
        String file4 = "C:/Users/rpjan/OneDrive - Erasmus University Rotterdam/A Algorithm Design/Assignment 1/instances/instance4.txt";
        String file5 = "C:/Users/rpjan/OneDrive - Erasmus University Rotterdam/A Algorithm Design/Assignment 1/instances/instance5.txt";
        String file6 = "C:/Users/rpjan/OneDrive - Erasmus University Rotterdam/A Algorithm Design/Assignment 1/instances/instance6.txt";
        String file7 = "C:/Users/rpjan/OneDrive - Erasmus University Rotterdam/A Algorithm Design/Assignment 1/instances/instance7.txt";
        String file8 = "C:/Users/rpjan/OneDrive - Erasmus University Rotterdam/A Algorithm Design/Assignment 1/instances/instance8.txt";
        String file9 = "C:/Users/rpjan/OneDrive - Erasmus University Rotterdam/A Algorithm Design/Assignment 1/instances/instance9.txt";
        String file10 = "C:/Users/rpjan/OneDrive - Erasmus University Rotterdam/A Algorithm Design/Assignment 1/instances/instance10.txt";

        List<String> files = List.of(file1, file2, file3, file4, file5, file6, file7, file8, file9, file10);
        List<readData.KnapsackInstance> instances = new java.util.ArrayList<>();

        for (String file : files) {
            try {
                readData.KnapsackInstance inst = readData.read(file);
                instances.add(inst);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }





    }
}