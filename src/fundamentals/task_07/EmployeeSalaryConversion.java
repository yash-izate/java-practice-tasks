/*
 * TASK 01: EMPLOYEE SALARY CONVERSION SYSTEM
 * Lecture: 05 - Type Conversion and Type Promotion
 * Difficulty: Intermediate
 *
 * SCENARIO:
 * A company needs a Java program to process employee salary information.
 * The system receives salary and bonus values in different numeric data
 * types and performs conversions for reporting.
 *
 * REQUIREMENTS:
 *
 * 1. Store an employee ID using int.
 *
 * 2. Store the employee's monthly salary using double.
 *
 * 3. Store the annual bonus percentage using float.
 *
 * 4. Calculate the annual salary:
 *      Annual Salary = Monthly Salary * 12
 *
 * 5. Calculate the bonus amount:
 *      Bonus Amount = Annual Salary * Bonus Percentage / 100
 *
 * 6. Calculate the total annual compensation:
 *      Total Compensation = Annual Salary + Bonus Amount
 *
 * 7. Convert the annual salary from double to int using explicit
 *    narrowing conversion.
 *
 * 8. Convert the employee ID from int to double using implicit
 *    widening conversion.
 *
 * 9. Demonstrate what happens when a value greater than the maximum
 *    byte range (127) is converted into byte.
 *
 * 10. Display all original values, converted values, and calculated
 *     salary information.
 *
 * CONSTRAINTS:
 *
 * - Use appropriate primitive data types.
 * - Demonstrate both implicit and explicit type conversion.
 * - Do not use BigDecimal.
 * - Do not hardcode calculated results.
 * - Use meaningful variable names.
 * - Add comments identifying each type conversion.
 *
 * EXPECTED OUTPUT FORMAT:
 *
 * ========== EMPLOYEE SALARY REPORT ==========
 *
 * Employee ID:
 * Monthly Salary:
 * Annual Bonus Percentage:
 *
 * Annual Salary:
 * Bonus Amount:
 * Total Annual Compensation:
 *
 * Annual Salary (int):
 * Employee ID (double):
 * Byte Conversion Result:
 *
 * ============================================
 */
package fundamentals.task_07;

public class EmployeeSalaryConversion {
    public static void main(String[] args) {

        // Employee information
        int employeeId = 101;
        double monthlySalary = 35000.75;
        float annualBonusPercentage = 10.5f;

        // Calculate annual salary
        double annualSalary = monthlySalary * 12;

        // Calculate bonus amount
        double bonusAmount = annualSalary * annualBonusPercentage / 100;

        // Calculate total annual compensation
        double totalCompensation = annualSalary + bonusAmount;

        // Explicit narrowing conversion: double to int
        int annualSalaryInt = (int) annualSalary;

        // Implicit widening conversion: int to double
        double employeeIdDouble = employeeId;

        // Explicit narrowing conversion: int to byte
        int number = 130;
        byte byteResult = (byte) number;

        // Display employee salary report
        System.out.println("========== EMPLOYEE SALARY REPORT ==========\n");

        System.out.println("Employee ID: " + employeeId);
        System.out.println("Monthly Salary: " + monthlySalary);
        System.out.println("Annual Bonus Percentage: " + annualBonusPercentage + "%");

        System.out.println("\nAnnual Salary: " + annualSalary);
        System.out.println("Bonus Amount: " + bonusAmount);
        System.out.println("Total Annual Compensation: " + totalCompensation);

        System.out.println("\nAnnual Salary (int): " + annualSalaryInt);
        System.out.println("Employee ID (double): " + employeeIdDouble);
        System.out.println("Byte Conversion Result: " + byteResult);

        System.out.println("\n============================================");
    }
}