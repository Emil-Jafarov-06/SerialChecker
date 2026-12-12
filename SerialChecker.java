import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SerialChecker {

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

        for (int from = 1; from <= transaction; from++) {
            for (int to = 1; to <= transaction; to++) {
                if (graph[from][to]) {
                    System.out.println("T" + from + " -> T" + to);
                }
            }
        }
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
}
