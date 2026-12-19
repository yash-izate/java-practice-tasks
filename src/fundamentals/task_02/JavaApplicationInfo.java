
/*
 * ============================================================
 * LECTURE 01 - PROGRAM 01 OF 05
 * TASK: JAVA APPLICATION INFORMATION DISPLAY
 * ============================================================
 *
 * Ticket ID   : JAVA-L01-P01
 * Project     : Internal Application Startup Module
 * Role        : Junior Java Developer
 * Difficulty  : Beginner
 *
 * BUSINESS SCENARIO:
 *
 * An IT company requires a basic Java application that displays
 * its application information when launched.
 *
 * FUNCTIONAL REQUIREMENTS:
 *
 * 1. Display application name.
 * 2. Display application version.
 * 3. Display developer name.
 * 4. Display programming language.
 * 5. Display developer role.
 * 6. Display a welcome message.
 *
 * EXPECTED OUTPUT:
 *
 * ==========================================
 *       JAVA APPLICATION INFORMATION
 * ==========================================
 *
 * Application Name : Employee Management System
 * Version          : 1.0
 * Developer        : Your Name
 * Language         : Java
 * Role             : Junior Java Developer
 *
 * Welcome to the application!
 *
 * ==========================================
 *
 * IMPLEMENTATION CONSTRAINTS:
 *
 * 1. Use Java 25.
 * 2. Create a public Java class.
 * 3. Use the main() method as the entry point.
 * 4. Use System.out.println() for displaying information.
 * 5. Use meaningful variable names.
 * 6. Do not use Scanner or user input.
 * 7. Do not use external libraries.
 *
 * CLASS NAME:
 * JavaApplicationInfo
 *
 * FILE NAME:
 * JavaApplicationInfo.java
 *
 * ============================================================
 */

package fundamentals.task_02;

public class JavaApplicationInfo {
    public static void main(String[] args) {
        String appName = "Employee Management System";
        String version = "1.0 beta";
        String developer = "Yash Izate";
        String language = "Java";
        String role = "Junior Java Developer";

        // output code
        System.out.println("==========================================================");
        System.out.printf("           %s%n","Java Application Information");
        System.out.println("==========================================================");
        System.out.printf("%-25s : %-25s%n","Application Name",appName);
        System.out.printf("%-25s : %-25s%n","Version",version);
        System.out.printf("%-25s : %-25s%n","Developer",developer);
        System.out.printf("%-25s : %-25s%n","Language", language);
        System.out.printf("%-25s : %-25s%n%n","Role",role);
        System.out.printf("Welcome to the Application!%n%n");
        System.out.println("==========================================================");
    }
}