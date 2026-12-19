/*
 * ============================================================
 * LECTURE 01 - PROGRAM 03 OF 05
 * TASK: JAVA COMMAND-LINE ARGUMENT PROCESSOR
 * ============================================================
 *
 * Ticket ID : JAVA-L01-P03
 * Project   : Employee Profile Configuration Module
 * Role      : Junior Java Developer
 * Difficulty: Beginner
 *
 * FUNCTIONAL REQUIREMENTS:
 * 1. Read employee name from command-line arguments.
 * 2. Read employee ID from command-line arguments.
 * 3. Read department from command-line arguments.
 * 4. Display formatted employee information.
 * 5. Display the number of received arguments.
 * 6. Display processing status.
 *
 * IMPLEMENTATION CONSTRAINTS:
 * 1. Use Java 25.
 * 2. Use String[] args.
 * 3. Do not use Scanner.
 * 4. Do not use loops.
 * 5. Do not use additional methods.
 * 6. Do not hardcode employee information.
 *
 * CLASS NAME: JavaArgumentProcessor
 * FILE NAME : JavaArgumentProcessor.java
 *
 * ============================================================
 */

package fundamentals.task_04;

public class JavaArgumentProcessor {
    public static void main(String[] args) {
        String employeeName = args[0];
        int employeeId = Integer.parseInt(args[1]);
        String employeeDepartment = args[2];

        System.out.println("============= EMPLOYEE PROFILE ==============");
        System.out.printf("%-20s : %-20d%n", "Employee Id", employeeId);
        System.out.printf("%-20s : %-20s%n", "Employee Name", employeeName);
        System.out.printf("%-20s : %-20s%n%n", "Employee Department", employeeDepartment);

        System.out.printf("%-20s : %-20d%n", "Argument Received", args.length);
        System.out.printf("%-20s : %-20s%n", "Status", "Processed Successfully");
        System.out.println("==============================================");
    }
}