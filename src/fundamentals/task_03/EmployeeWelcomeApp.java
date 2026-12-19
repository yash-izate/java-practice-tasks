/*
 * ============================================================
 * LECTURE 01 - PROGRAM 02
 * TASK: EMPLOYEE WELCOME APPLICATION
 * ============================================================
 *
 * Ticket ID   : JAVA-L01-P02
 * Project     : Employee Registration Module
 * Role        : Junior Java Developer
 * Difficulty  : Beginner
 *
 * BUSINESS SCENARIO:
 * Create a Java application that collects basic employee
 * information and displays a personalized welcome summary.
 *
 * FUNCTIONAL REQUIREMENTS:
 * 1. Read employee full name.
 * 2. Read employee ID.
 * 3. Read department.
 * 4. Read designation.
 * 5. Display formatted employee details.
 * 6. Display a personalized welcome message.
 *
 * IMPLEMENTATION CONSTRAINTS:
 * 1. Use Java 25.
 * 2. Use Scanner for input.
 * 3. Use appropriate data types.
 * 4. Use nextLine() for full-line input.
 * 5. Use printf() for formatted output.
 * 6. Close Scanner appropriately.
 * 7. Do not use arrays or loops.
 * 8. Implement everything inside main().
 *
 * CLASS NAME: EmployeeWelcomeApp
 * FILE NAME : EmployeeWelcomeApp.java
 *
 * ============================================================
 */

package fundamentals.task_03;

import java.util.Scanner;

public class EmployeeWelcomeApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Employee Full Name: ");
        String employeeName = sc.nextLine();
        System.out.print("Enter Employee ID: ");
        int employeeId = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Employee Department: ");
        String employeeDepartment = sc.nextLine();
        System.out.print("Enter Employee Designation: ");
        String employeeDesignation = sc.nextLine();
        sc.close();

        // display details
        System.out.println("========================================");
        System.out.println("             Employee Details           ");
        System.out.println("========================================");
        System.out.printf("%-20s : %-25s%n", "Employee Name", employeeName);
        System.out.printf("%-20s : %-25d%n", "Employee ID", employeeId);
        System.out.printf("%-20s : %-25s%n", "Employee Department", employeeDepartment);
        System.out.printf("%-20s : %-25s%n%n", "Employee Designation", employeeDesignation);
        System.out.println("Welcome " + employeeName + "!");
        System.out.println("We are glad to have you in our company.");
        System.out.println("========================================");

    }
}