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
