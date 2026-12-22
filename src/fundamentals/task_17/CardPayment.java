package fundamentals.task_17;

public class CardPayment implements  Payment {
    private String cardHolderName;
    private String lastFourDigits;

    public CardPayment(String cardHolderName, String lastFourDigits) {
        this.cardHolderName = cardHolderName;
        this.lastFourDigits = lastFourDigits;
    }

    @Override
    public boolean processPayment(double amount) {
        if (amount <= 0) {
            System.out.println("Enter valid amount!");
        return false;
        }
        displayPaymentStatus();
        return true;
    }
}