/*
 * ============================================================
 * LECTURE 01 - PROGRAM 05 OF 05
 * TASK: JAVA ENVIRONMENT INFORMATION REPORTER
 * ============================================================
 *
 * Ticket ID : JAVA-L01-P05
 * Project   : Java Application Environment Diagnostics
 * Role      : Junior Java Developer
 * Difficulty: Beginner-Intermediate
 *
 * BUSINESS SCENARIO:
 * Develop a diagnostic application that displays information
 * about the Java runtime and operating system.
 *
 * FUNCTIONAL REQUIREMENTS:
 * 1. Display Java version.
 * 2. Display JVM name.
 * 3. Display operating system name.
 * 4. Display operating system architecture.
 * 5. Display current working directory.
 * 6. Display application status.
 *
 * IMPLEMENTATION CONSTRAINTS:
 * 1. Use Java 25.
 * 2. Use System.getProperty().
 * 3. Store values in meaningful variables.
 * 4. Use printf() and println().
 * 5. Do not use Scanner.
 * 6. Do not use loops or arrays.
 * 7. Do not use external libraries.
 * 8. Implement everything inside main().
 *
 * CLASS NAME: JavaEnvironmentReporter
 * FILE NAME : JavaEnvironmentReporter.java
 *
 * ============================================================
 */

package fundamentals.task_06;

public class JavaEnvironmentReporter {
    public static void main(String[] args) {

        String javaVersion = System.getProperty("java.version");
        String jvmName = System.getProperty("java.vm.name");
        String operatingSystem = System.getProperty("os.name");
        String architecture = System.getProperty("os.arch");
        String workingDirectory = System.getProperty("user.dir");

        System.out.println("============================================");
        System.out.println("       JAVA ENVIRONMENT DIAGNOSTICS");
        System.out.println("============================================");

        System.out.printf("%-20s : %s%n", "Java Version", javaVersion);
        System.out.printf("%-20s : %s%n", "JVM Name", jvmName);
        System.out.printf("%-20s : %s%n", "Operating System", operatingSystem);
        System.out.printf("%-20s : %s%n", "Architecture", architecture);
        System.out.printf("%-20s : %s%n", "Working Directory", workingDirectory);

        System.out.println("============================================");
        System.out.printf("%-20s : %s%n", "Application Status",
                "Running Successfully");
        System.out.println("============================================");
    }
}