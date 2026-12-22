package fundamentals.task_17;

public class PaymentProcessingSystem {
    public static void main(String[] args) {
        Payment.displayPaymentGateway();

        Payment upiPayment = new UpiPayment("1x000A9", "Yash Izate");
        Payment cardPayment = new CardPayment("Rahul Kapse", "7689");

        upiPayment.processPayment(1000);
        cardPayment.processPayment(6000);

        upiPayment.displayPaymentStatus();
        cardPayment.displayPaymentStatus();

        // why not happening
        // upiPayment.processRefund(100);
    }
}