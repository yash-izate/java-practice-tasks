/*
 * ============================================================
 * LECTURE 01 - PROGRAM 04 OF 05
 * TASK: COMPANY INFORMATION MODULE
 * ============================================================
 *
 * Ticket ID : JAVA-L01-P04
 * Project   : Employee Management Application
 * Class     : CompanyInfo
 *
 * FUNCTIONAL REQUIREMENTS:
 * 1. Store company name.
 * 2. Store company location.
 * 3. Store company industry.
 * 4. Display company information.
 * 5. Display a company introduction message.
 *
 * IMPLEMENTATION CONSTRAINTS:
 * 1. Use Java 25.
 * 2. Create a separate Java class.
 * 3. Do not include main() in this class.
 * 4. Do not use Scanner, loops or arrays.
 *
 * FILE NAME: CompanyInfo.java
 *
 * ============================================================
 */

package fundamentals.task_05;

public class EmployeeManagementApp {
    public static void main(String[] args) {
        CompanyInfo companyInfo = new CompanyInfo("PSK Technologies", "Nagpur", "Information Technology");

        System.out.println("========================================================");
        System.out.println("             EMPLOYEE MANAGEMENT APPLICATION            ");
        System.out.println("========================================================");

        // display info
        companyInfo.display();

        System.out.println("\nEmployee Management Application Started Successfully\n");
        System.out.println("========================================================");
    }
}