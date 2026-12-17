
/*
 * ============================================================
 * TASK 01: EMPLOYEE MONTHLY PAYROLL CALCULATOR
 * ============================================================
 *
 * Ticket ID    : JAVA-DEV-001
 * Project      : Employee Management System
 * Assigned By : Senior Java Developer
 * Difficulty   : Beginner
 *
 * BUSINESS SCENARIO:
 *
 * An IT company wants to automate its employee monthly salary
 * calculation process.
 *
 * Develop a Java application that accepts employee details,
 * calculates salary components and generates a monthly payslip.
 *
 * FUNCTIONAL REQUIREMENTS:
 *
 * 1. Accept the following employee details:
 *      - Employee ID
 *      - Employee Name
 *      - Department
 *      - Basic Salary
 *
 * 2. Calculate the following allowances:
 *      - HRA = 20% of Basic Salary
 *      - DA  = 10% of Basic Salary
 *      - TA  = 5% of Basic Salary
 *
 * 3. Calculate Gross Salary:
 *      Gross Salary = Basic Salary + HRA + DA + TA
 *
 * 4. Deduct Professional Tax:
 *      Professional Tax = Rs. 200
 *
 * 5. Calculate Net Salary:
 *      Net Salary = Gross Salary - Professional Tax
 *
 * 6. Display a properly formatted employee salary slip.
 *
 * INPUT SPECIFICATIONS:
 *
 * Employee ID   : Integer
 * Employee Name : String
 * Department    : String
 * Basic Salary  : Double
 *
 * OUTPUT SPECIFICATIONS:
 *
 * Display:
 *      - Employee details
 *      - Basic salary
 *      - HRA
 *      - DA
 *      - Travel Allowance
 *      - Gross Salary
 *      - Professional Tax
 *      - Net Salary
 *
 * SAMPLE INPUT:
 *
 * Employee ID   : 1001
 * Employee Name : Rahul
 * Department    : Development
 * Basic Salary  : 30000
 *
 * EXPECTED OUTPUT:
 *
 * ========== EMPLOYEE PAYSLIP ==========
 *
 * Employee ID       : 1001
 * Employee Name     : Rahul
 * Department        : Development
 *
 * Basic Salary      : 30000.00
 * HRA (20%)         : 6000.00
 * DA (10%)          : 3000.00
 * Travel Allowance  : 1500.00
 *
 * Gross Salary      : 40500.00
 * Professional Tax  : 200.00
 *
 * Net Salary        : 40300.00
 *
 * ======================================
 *
 * IMPLEMENTATION CONSTRAINTS:
 *
 * 1. Use Java 25.
 * 2. Use Scanner for user input.
 * 3. Use appropriate Java data types.
 * 4. Use final constants for fixed percentages and tax.
 * 5. Use printf() for formatted output.
 * 6. Use meaningful variable names.
 * 7. Do not hardcode employee information.
 * 8. Do not use external libraries or frameworks.
 * ============================================================
 */
package fundamentals.task_01;

import java.util.Scanner;

public class EmployeePayrollCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Welcome to Employee Payroll Calculator!");

        System.out.print("Enter Employee Id: ");
        int employeeId = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Employee Name: ");
        String employeeName = sc.nextLine();
        System.out.print("Enter Employee Department: ");
        String department = sc.nextLine();
        System.out.print("Enter Employee Salary: ");
        double baseSalary = sc.nextDouble();
        sc.close();

        final double HRA_RATE = 0.2;
        final double DA_RATE = 0.1;
        final  double TRAVEL_ALLOWANCE_RATE = 0.05;
        final double PROFESSIONAL_TAX = 200;

        double grossSalary = baseSalary + HRA_RATE * baseSalary + DA_RATE * baseSalary + TRAVEL_ALLOWANCE_RATE * baseSalary;

        double netSalary = grossSalary - PROFESSIONAL_TAX;

        System.out.println("========== EMPLOYEE PAYSLIP ==========");
        System.out.printf("%-25s : %10d%n","Employee Id", employeeId);
        System.out.printf("%-25s : %10s%n","Employee Name", employeeName);
        System.out.printf("%-25s : %10s%n%n","Department", department);
        System.out.printf("%-25s : %10.2f%n","Base Salary", baseSalary);
        System.out.printf("%-25s : %10.2f%n","HRA (20%)", baseSalary* HRA_RATE);
        System.out.printf("%-25s : %10.2f%n","DA (10%)", baseSalary * DA_RATE);
        System.out.printf("%-25s : %10.2f%n%n","Travel Allowance (5%)", baseSalary * TRAVEL_ALLOWANCE_RATE);
        System.out.printf("%-25s : %10.2f%n","Gross Salary", grossSalary);
        System.out.printf("%-25s : %10.2f%n%n","Professional Tax", PROFESSIONAL_TAX);
        System.out.printf("%-25s : %10.2f%n%n","Net Salary", netSalary);
        System.out.printf("=======================================");
    }
}