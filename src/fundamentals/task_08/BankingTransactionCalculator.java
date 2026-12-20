/*
 * ============================================================
 * TASK 01: BANKING TRANSACTION CALCULATOR
 * ============================================================
 *
 * LECTURE: 06 - OPERATORS IN JAVA
 * DIFFICULTY: Intermediate
 *
 * SCENARIO:
 *
 * A bank requires a basic transaction calculator to process
 * customer account balances and perform financial operations.
 *
 * REQUIREMENTS:
 *
 * 1. Declare an account number using long.
 *
 * 2. Initialize an account balance using double.
 *
 * 3. Declare deposit and withdrawal amounts.
 *
 * 4. Perform the following arithmetic operations:
 *
 *      - Addition
 *      - Subtraction
 *      - Multiplication
 *      - Division
 *      - Modulus
 *
 * 5. Demonstrate compound assignment operators:
 *
 *      +=, -=, *=, /=, %=
 *
 * 6. Demonstrate pre-increment and post-increment using
 *    transaction counters.
 *
 * 7. Demonstrate pre-decrement and post-decrement.
 *
 * 8. Compare the account balance against a minimum balance
 *    using relational operators.
 *
 * 9. Use logical operators to evaluate:
 *
 *      - Whether the balance is above the minimum balance.
 *      - Whether the withdrawal amount is within the balance.
 *      - Whether the account satisfies both conditions.
 *
 * 10. Demonstrate the difference between:
 *
 *      - Logical AND (&&)
 *      - Bitwise AND (&)
 *      - Logical OR (||)
 *      - Bitwise OR (|)
 *
 * 11. Display the results of all operations.
 *
 * CONSTRAINTS:
 *
 * - Use appropriate primitive data types.
 * - Use meaningful variable names.
 * - Do not use Scanner or command-line arguments.
 * - Do not use conditional statements or loops.
 * - Do not hardcode calculated results.
 * - Add comments explaining important operations.
 *
 * EXPECTED OUTPUT:
 *
 * ========== BANKING TRANSACTION REPORT ==========
 *
 * Account Number:
 * Initial Balance:
 * Deposit Amount:
 * Withdrawal Amount:
 *
 * Arithmetic Operations:
 * Addition:
 * Subtraction:
 * Multiplication:
 * Division:
 * Modulus:
 *
 * Compound Assignment:
 * Updated Balance:
 *
 * Increment and Decrement:
 * Pre-Increment:
 * Post-Increment:
 * Pre-Decrement:
 * Post-Decrement:
 *
 * Relational Operations:
 * Balance Above Minimum:
 * Withdrawal Within Balance:
 *
 * Logical Operations:
 * Logical AND:
 * Logical OR:
 *
 * Bitwise Operations:
 * Bitwise AND:
 * Bitwise OR:
 *
 * ============================================================
 * END OF TASK
 * ============================================================
 */

package fundamentals.task_08;

public class BankingTransactionCalculator {

    public static void main(String[] args) {

        // Account information
        long accountNumber = 12345678901L;
        double initialBalance = 25000.50;
        double depositAmount = 5000.25;
        double withdrawalAmount = 3000.75;

        // Arithmetic operators
        double addition = depositAmount + withdrawalAmount;
        double subtraction = depositAmount - withdrawalAmount;
        double multiplication = depositAmount * 2;
        double division = depositAmount / 2;
        double modulus = depositAmount % 1000;

        // Compound assignment operators
        double updatedBalance = initialBalance;
        updatedBalance += depositAmount;
        updatedBalance -= withdrawalAmount;
        updatedBalance *= 1.0;
        updatedBalance /= 1.0;
        updatedBalance %= 30000;

        // Increment and decrement operators
        int transactionCounter = 5;

        int preIncrement = ++transactionCounter;

        int postIncrement = transactionCounter++;

        int preDecrement = --transactionCounter;

        int postDecrement = transactionCounter--;

        // Relational operators
        double minimumBalance = 1000;

        boolean balanceAboveMinimum = initialBalance > minimumBalance;

        boolean withdrawalWithinBalance =
                withdrawalAmount <= initialBalance;

        // Logical operators
        boolean logicalAnd =
                balanceAboveMinimum && withdrawalWithinBalance;

        boolean logicalOr =
                balanceAboveMinimum || withdrawalWithinBalance;

        // Demonstrating short-circuit evaluation
        int logicalCounter = 10;

        boolean shortCircuitAnd =
                false && (++logicalCounter > 10);

        boolean shortCircuitOr =
                true || (++logicalCounter > 10);

        // Bitwise operators
        int a = 12; // 1100
        int b = 10; // 1010

        int bitwiseAnd = a & b;
        int bitwiseOr = a | b;
        int bitwiseXor = a ^ b;
        int bitwiseComplement = ~a;

        // Display report
        System.out.println("========== BANKING TRANSACTION REPORT ==========\n");

        System.out.println("Account Number: " + accountNumber);
        System.out.println("Initial Balance: " + initialBalance);
        System.out.println("Deposit Amount: " + depositAmount);
        System.out.println("Withdrawal Amount: " + withdrawalAmount);

        System.out.println("\nArithmetic Operations:");
        System.out.println("Addition: " + addition);
        System.out.println("Subtraction: " + subtraction);
        System.out.println("Multiplication: " + multiplication);
        System.out.println("Division: " + division);
        System.out.println("Modulus: " + modulus);

        System.out.println("\nCompound Assignment:");
        System.out.println("Updated Balance: " + updatedBalance);

        System.out.println("\nIncrement and Decrement:");
        System.out.println("Pre-Increment: " + preIncrement);
        System.out.println("Post-Increment: " + postIncrement);
        System.out.println("Pre-Decrement: " + preDecrement);
        System.out.println("Post-Decrement: " + postDecrement);

        System.out.println("\nRelational Operations:");
        System.out.println("Balance Above Minimum: " + balanceAboveMinimum);
        System.out.println("Withdrawal Within Balance: " + withdrawalWithinBalance);

        System.out.println("\nLogical Operations:");
        System.out.println("Logical AND: " + logicalAnd);
        System.out.println("Logical OR: " + logicalOr);
        System.out.println("Short Circuit AND: " + shortCircuitAnd);
        System.out.println("Short Circuit OR: " + shortCircuitOr);
        System.out.println("Logical Counter: " + logicalCounter);

        System.out.println("\nBitwise Operations:");
        System.out.println("Bitwise AND: " + bitwiseAnd);
        System.out.println("Bitwise OR: " + bitwiseOr);
        System.out.println("Bitwise XOR: " + bitwiseXor);
        System.out.println("Bitwise Complement: " + bitwiseComplement);

        System.out.println("\n================================================");
    }
}