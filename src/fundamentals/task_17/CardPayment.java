package fundamentals.task_17;

public class CardPayment implements Payment {

    private String cardHolderName;
    private String lastFourDigits;

    public CardPayment(String cardHolderName, String lastFourDigits) {
        this.cardHolderName = cardHolderName;
        this.lastFourDigits = lastFourDigits;
    }

    @Override
    public boolean processPayment(double amount) {

        if (!Double.isFinite(amount) || amount <= 0) {
            System.out.println("Invalid payment amount.");
            return false;
        }

        System.out.println("\nCard Payment Successful");
        System.out.println("Card Holder: " + cardHolderName);
        System.out.println("Card Number: XXXX-XXXX-XXXX-" + lastFourDigits);
        System.out.println("Amount Paid: ₹" + amount);

        return true;
    }
}