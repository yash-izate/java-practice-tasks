package fundamentals.task_21;

import java.util.*;

public final class WalletAccount {
    private final int accountId;
    private final String accountHolderName;
    private final double initialBalance;
    private final Date accountCreationDate;

    public WalletAccount(int accountId, String accountHolderName, double initialBalance, Date accountCreationDate) {
        if (accountId <= 0) {
            throw new IllegalArgumentException("Enter valid account id!");
        }
        if (accountHolderName == null || accountHolderName.isBlank()) {
            throw new IllegalArgumentException("Enter valid accountholder name!");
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
        this.accountCreationDate = accountCreationDate;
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

    public Date getAccountCreationDate() {
        return accountCreationDate;
    }

    public String displayAccountDetails() {
        return "==================================\n" + "Account Id: " + accountId + "\n" + "Account Holder Name: " + accountHolderName + "\n" + "Initial " + "Balance: " + initialBalance + "\n" + "Timestamp: " + accountCreationDate + "\n" + "==================================\n";
    }
}