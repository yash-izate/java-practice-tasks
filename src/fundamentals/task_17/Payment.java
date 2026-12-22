package fundamentals.task_17;

public interface Payment {

    boolean processPayment(double amount);

    default void displayPaymentStatus() {
        System.out.println("Payment status: Payment interface active");
    }

    static void displayPaymentGateway() {
        System.out.println("Welcome to the Payment Gateway");
    }
}