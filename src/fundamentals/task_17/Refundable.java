package fundamentals.task_17;

public interface Refundable {

    boolean processRefund(double amount);

    default void displayRefundPolicy() {
        System.out.println("Refund Policy: Refunds are processed for valid transactions.");
    }
}