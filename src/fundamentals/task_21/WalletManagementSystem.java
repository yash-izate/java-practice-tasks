package fundamentals.task_21;

import java.util.Date;

public class WalletManagementSystem {

    public static void main(String[] args) {

        // Create original Date objects
        Date date1 = new Date();
        Date date2 = new Date();

        // Create wallet accounts
        WalletAccount walletAccount1 = new WalletAccount(1001, "Yash Izate", 36000, date1);

        WalletAccount walletAccount2 = new WalletAccount(1002, "Sharwari Mondhe", 56000, date2);

        System.out.println("============== ACCOUNT RECORDS ==============");

        System.out.println(walletAccount1.displayAccountDetails());
        System.out.println(walletAccount2.displayAccountDetails());

        // TEST 1: Modify original Date object
        System.out.println("\n============== DEFENSIVE COPY TEST 1 ==============");

        System.out.println("Original account date:");
        System.out.println(walletAccount1.getAccountCreationDate());

        date1.setTime(0);

        System.out.println("\nModified external Date:");
        System.out.println(date1);

        System.out.println("\nAccount date after external modification:");
        System.out.println(walletAccount1.getAccountCreationDate());

        // TEST 2: Modify Date returned by getter
        System.out.println("\n============== DEFENSIVE COPY TEST 2 ==============");

        Date externalDate = walletAccount1.getAccountCreationDate();

        System.out.println("Date received from getter:");
        System.out.println(externalDate);

        externalDate.setTime(0);

        System.out.println("\nModified getter Date:");
        System.out.println(externalDate);

        System.out.println("\nAccount date after getter modification:");
        System.out.println(walletAccount1.getAccountCreationDate());
    }
}