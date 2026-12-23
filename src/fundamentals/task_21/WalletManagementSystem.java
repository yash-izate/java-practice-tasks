/*
 * TASK 01: DIGITAL WALLET ACCOUNT SYSTEM
 *
 * Scenario:
 * A digital payment company needs an immutable WalletAccount class.
 * Once a wallet account is created, its account information must
 * never be modified.
 *
 * Requirements:
 *
 * 1. Create a final class named WalletAccount.
 *
 * 2. Declare the following private final instance variables:
 *      - int accountId
 *      - String accountHolderName
 *      - double initialBalance
 *      - java.util.Date accountCreationDate
 *
 * 3. Create a parameterised constructor that initialises all fields.
 *
 * 4. Validate the constructor inputs:
 *      - accountId must be greater than zero.
 *      - accountHolderName must not be null or blank.
 *      - initialBalance must not be negative.
 *      - accountCreationDate must not be null.
 *
 * 5. Implement getter methods for all instance variables.
 *
 * 6. Implement defensive copying for accountCreationDate:
 *      - Copy the Date object received by the constructor.
 *      - Return a defensive copy from its getter.
 *      - External modifications must not change the internal date.
 *
 * 7. Do not create setter methods.
 *
 * 8. Create a method named displayAccountDetails() that returns
 *    all account information as a String.
 *
 * 9. Create a main class named WalletManagementSystem.
 *
 * 10. In the main method:
 *       - Create at least two WalletAccount objects.
 *       - Display both account records.
 *       - Attempt to modify the original Date object passed to
 *         the constructor and verify that the account date remains
 *         unchanged.
 *       - Attempt to modify the Date object returned by the getter
 *         and verify that the account date remains unchanged.
 *
 * Constraints:
 *      - Do not use setters.
 *      - Do not expose mutable internal objects.
 *      - Do not use inheritance for WalletAccount.
 *      - Do not use records or external libraries.
 *
 * Expected learning:
 *      - Immutable class design
 *      - final class and final fields
 *      - Constructor-based initialisation
 *      - Encapsulation
 *      - Defensive copying
 *
 * Evaluation: 100 marks
 */
package fundamentals.task_21;

import java.util.Date;

public class WalletManagementSystem {
    public static void main(String[] args) {
        WalletAccount walletAccount1 = new WalletAccount(1001,"Yash Izate", 36_000, new Date());
        WalletAccount walletAccount2 = new WalletAccount(1002,"Sharwari Mondhe", 56_000, new Date());

        System.out.println("%%%%%%%%%%%%%% ACCOUNT RECORDS %%%%%%%%%%%%%%");
        System.out.println(walletAccount1.displayAccountDetails());
        System.out.println(walletAccount2.displayAccountDetails());

    }
}