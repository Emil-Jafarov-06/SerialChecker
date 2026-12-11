public class Operation {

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

    @Override
    public String toString() {
        return "T" + transaction + " " + time + " " + type + "(" + item + ")";
    }
}
