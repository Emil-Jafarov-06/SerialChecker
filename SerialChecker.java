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

        for (Operation op : operations) {
            System.err.println(op);
        }
    }
}
