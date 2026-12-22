package fundamentals.task_17;

public class UpiPayment implements Payment, Refundable{
    private String upiId;
    private String accountHolderName;

    public UpiPayment(String upiId, String accountHolderName) {
        this.upiId = upiId;
        this.accountHolderName = accountHolderName;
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

    @Override
    public boolean processRefund(double amount) {
        System.out.println("Processing Refund!");
        return false;
    }
}