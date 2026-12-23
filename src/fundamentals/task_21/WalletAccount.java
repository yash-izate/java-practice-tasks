package fundamentals.task_21;

import java.util.Date;

public final class WalletAccount {

    private final int accountId;
    private final String accountHolderName;
    private final double initialBalance;
    private final Date accountCreationDate;

    public WalletAccount(int accountId, String accountHolderName,
                         double initialBalance, Date accountCreationDate) {

        if (accountId <= 0) {
            throw new IllegalArgumentException("Enter valid account ID!");
        }

        if (accountHolderName == null || accountHolderName.isBlank()) {
            throw new IllegalArgumentException("Enter valid account holder name!");
        }

        if (!Double.isFinite(initialBalance) || initialBalance < 0) {
            throw new IllegalArgumentException("Enter valid initial balance!");
        }

        if (accountCreationDate == null) {
            throw new IllegalArgumentException("Enter valid date!");
        }

        this.accountId = accountId;
        this.accountHolderName = accountHolderName;
        this.initialBalance = initialBalance;

        // Defensive copy during object creation
        this.accountCreationDate = new Date(accountCreationDate.getTime());
    }

    public int getAccountId() {
        return accountId;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public double getInitialBalance() {
        return initialBalance;
    }

    // Return a defensive copy
    public Date getAccountCreationDate() {
        return new Date(accountCreationDate.getTime());
    }

    public String displayAccountDetails() {
        return "==================================\n"
                + "Account ID: " + accountId + "\n"
                + "Account Holder Name: " + accountHolderName + "\n"
                + "Initial Balance: ₹" + initialBalance + "\n"
                + "Account Creation Date: " + accountCreationDate + "\n"
                + "==================================\n";
    }
}