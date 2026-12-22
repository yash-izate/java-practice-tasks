package fundamentals.task_17;

public class UpiPayment implements Payment, Refundable {

    private String upiId;
    private String accountHolderName;

    public UpiPayment(String upiId, String accountHolderName) {
        this.upiId = upiId;
        this.accountHolderName = accountHolderName;
    }

    @Override
    public boolean processPayment(double amount) {

        if (!isValidAmount(amount)) {
            System.out.println("Invalid payment amount.");
            return false;
        }

        System.out.println("\nUPI Payment Successful");
        System.out.println("Account Holder: " + accountHolderName);
        System.out.println("UPI ID: " + upiId);
        System.out.println("Amount Paid: ₹" + amount);

        return true;
    }

    @Override
    public boolean processRefund(double amount) {

        if (!isValidAmount(amount)) {
            System.out.println("Invalid refund amount.");
            return false;
        }

        System.out.println("\nUPI Refund Successful");
        System.out.println("Account Holder: " + accountHolderName);
        System.out.println("Refund Amount: ₹" + amount);

        return true;
    }

    private boolean isValidAmount(double amount) {
        return Double.isFinite(amount) && amount > 0;
    }
}