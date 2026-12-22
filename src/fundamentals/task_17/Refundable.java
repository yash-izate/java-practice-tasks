package fundamentals.task_17;

public interface Refundable {
    boolean processRefund(double amount);

    default void displayRefundPolicy() {
        System.out.println("Refunds are processed according to company policy.");
    }

}