package fundamentals.task_17;

public class PaymentProcessingSystem {

    public static void main(String[] args) {

        Payment.displayPaymentGateway();

        // UPI payment object
        UpiPayment upi = new UpiPayment("yash@upi", "Yash Izate");

        // Same object accessed through two interfaces
        Payment upiPayment = upi;
        Refundable upiRefund = upi;

        // Card payment object
        Payment cardPayment = new CardPayment("Rahul Sharma", "4567");

        System.out.println("\n===== UPI PAYMENT =====");

        upiPayment.displayPaymentStatus();

        boolean upiSuccess = upiPayment.processPayment(2500);

        if (upiSuccess) {
            System.out.println("\n===== UPI REFUND =====");

            upiRefund.displayRefundPolicy();
            upiRefund.processRefund(500);
        }

        System.out.println("\n===== CARD PAYMENT =====");

        cardPayment.displayPaymentStatus();
        cardPayment.processPayment(3500);

        System.out.println("\n===== INVALID PAYMENT TEST =====");

        upiPayment.processPayment(-500);
        upiRefund.processRefund(0);
        cardPayment.processPayment(Double.NaN);
    }
}