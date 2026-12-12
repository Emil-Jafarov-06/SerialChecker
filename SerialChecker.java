import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SerialChecker {

    enum OperationType {
        READ,
        WRITE
    }

    static class Operation {

        private final int transaction;
        private final int time;
        private final OperationType type;
        private final String item;

        public Operation(int transaction, int time, OperationType type, String item) {
            this.transaction = transaction;
            this.time = time;
            this.type = type;
            this.item = item;
        }

        public int getTransaction() {
            return transaction;
        }

        public int getTime() {
            return time;
        }

        public OperationType getType() {
            return type;
        }

        public String getItem() {
            return item;
        }

        @Override
        public String toString() {
            return "T" + transaction + " " + time + " " + type + "(" + item + ")";
        }
    }

    public static void main(String[] args) {
        List<Operation> operations = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        int transaction = 0;

        while (scanner.hasNextLine()) {
            String line = scanner.nextLine().trim();
            if (line.isEmpty()) {
                continue;
            }
            if (line.equals("T")) {
                transaction++;
                continue;
            }

            String[] parts = line.split("[,()]");
            int time = Integer.parseInt(parts[0].trim());
            OperationType type = OperationType.valueOf(parts[1].trim());
            String item = parts[2].trim();

            operations.add(new Operation(transaction, time, type, item));
        }

        boolean[][] graph = buildPrecedenceGraph(operations, transaction);

        System.out.println(hasCycle(graph) ? 0 : 1);
    }

    static boolean[][] buildPrecedenceGraph(List<Operation> operations, int transactionCount) {
        boolean[][] directedConflictGraph = new boolean[transactionCount + 1][transactionCount + 1];

        for (Operation a : operations) {
            for (Operation b : operations) {
                if (a.getTime() < b.getTime() && conflicts(a, b)) {
                    directedConflictGraph[a.getTransaction()][b.getTransaction()] = true;
                }
            }
        }
        return directedConflictGraph;
    }

    static boolean conflicts(Operation a, Operation b) {
        if (a.getTransaction() != b.getTransaction()
                && a.getItem().equals(b.getItem())
                && (a.getType() == OperationType.WRITE || b.getType() == OperationType.WRITE)) {
            return true;
        }
        return false;
    }

    static boolean hasCycle(boolean[][] graph) {
        int[] state = new int[graph.length];

        for (int t = 1; t < graph.length; t++) {
            if (state[t] == 0) {
                if (reachesCycle(graph, t, state)) {
                    return true;
                }
            }
        }
        return false;
    }

    static boolean reachesCycle(boolean[][] graph, int t, int[] state) {
        state[t] = 1;

        for (int next = 1; next < graph.length; next++) {
            if (!graph[t][next]) continue;
            if (state[next] == 1) return true;
            if (state[next] == 0
                    && reachesCycle(graph, next, state)) return true;
        }
        state[t] = 2;
        return false;
    }
}
