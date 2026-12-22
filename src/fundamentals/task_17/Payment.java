package fundamentals.task_17;

public interface Payment {
    boolean processPayment(double amount);

    default void displayPaymentStatus() {
        System.out.println("Payment processing completed.");
    }

    static void displayPaymentGateway() {
        System.out.println("Company Payment Gateway");
    }

}