package fundamentals.task_28;

import java.io.*;
import java.util.Scanner;

public class ExaminationManagementSystem {

    public static final String FILE_PATH = "src/fundamentals/task_28/student_results.txt";

    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(System.in);

        System.out.print("Number of student records: ");
        int noOfRecords = sc.nextInt();

        if (noOfRecords < 1) {
            System.out.println("Enter valid number of records!");
            return;
        }

        // take input
        StudentResult[] studentResults = collectStudentRecords(sc, noOfRecords);


        // write records to a file
        writeStudentRecords(studentResults);

        // read records from file
        readStudentRecords();

        // report analytics
        System.out.println("=================== RECORD ANALYTICS ====================");
        // calculate avg percentage
        calculateAveragePercentage();

        // pass fail count
        countPassFail();

        // combined function
        calculateStudentStatistics();

        sc.close();
    }

    public static StudentResult[] collectStudentRecords(Scanner sc, int noOfRecords) {

        StudentResult[] studentResults = new StudentResult[noOfRecords];

        for (int i = 0; i < noOfRecords; i++) {

            System.out.println("\nStudent Record " + (i + 1));

            System.out.print("Enter Student Id: ");
            int studentId = sc.nextInt();
            sc.nextLine();
            System.out.print("Enter Student Name: ");
            String studentName = sc.nextLine();
            System.out.print("Enter Subject Name: ");
            String subjectName = sc.nextLine();
            System.out.print("Enter Marks Obtained: ");
            double marks = sc.nextDouble();
            System.out.print("Enter Total Marks: ");
            double maximumMarks = sc.nextDouble();

            try {
                studentResults[i] = new StudentResult(studentId, studentName, subjectName, maximumMarks, marks);
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid record: " + e.getMessage());
                i--;
            }
        }
        return studentResults;
    }

    public static void writeStudentRecords(StudentResult[] studentResults) {

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH))) {

            System.out.println("Writing Student Records.................!");
            writer.write("============ Student Records ============");
            writer.newLine();

            for (StudentResult studentResult : studentResults) {
                writer.write(studentResult.displayStudentReport());
                writer.newLine();
            }

            System.out.println("File Written Successfully!");

        } catch (IOException e) {
            System.out.println("Unable to process student records.");
            System.out.println("Reason: " + e.getMessage());
        }
    }

    public static void readStudentRecords() {
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH))) {

            System.out.println("Reading Student Records.........!");
            String line;

            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }

            System.out.println("File Reading Successfully!");
        } catch (IOException e) {
            System.out.println("Unable to process student records.");
            System.out.println("Reason: " + e.getMessage());
        }
    }

    public static void calculateAveragePercentage() {
        double totalPercentage = 0;
        int percentageCount = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH))) {

            String line;

            while ((line = reader.readLine()) != null) {
                if (line.startsWith("Percentage: ")) {
                    double percentage = Double.parseDouble(line.substring("Percentage: ".length()).trim());
                    totalPercentage += percentage;
                    percentageCount++;
                }
            }

            if (percentageCount > 0) {
                double averagePercentage = totalPercentage / percentageCount;
                System.out.printf("%nAverage Student Percentage: %.2f%n", averagePercentage);
            } else {
                System.out.println("No valid percentages found.");
            }

        } catch (IOException | NumberFormatException e) {
            System.out.println("Error calculating average: " + e.getMessage());
        }
    }

    public static void countPassFail() {
        int pass = 0;
        int fail = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH))) {
            String line;

            while ((line = reader.readLine()) != null) {
                if (line.startsWith("Result: ")) {
                    String result = line.substring("Result: ".length()).trim();

                    if (result.equals("Pass")) {
                        pass++;
                    } else if (result.equals("Fail")){
                        fail++;
                    } else {
                        System.out.println("Result: Invalid");
                        return;
                    }
                }
            }
            System.out.println("Total Pass Students: " + pass);
            System.out.println("Total Fail Students: " + fail);

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static void calculateStudentStatistics() {
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH))) {

            String line;
            double totalPercentage = 0.0;
            int percentageCount = 0;
            double highestPercentage = -1;
            int passCount = 0;
            int failCount = 0;

            while ((line = reader.readLine()) != null) {

                if (line.startsWith("Percentage: ")) {
                    double percentage = Double.parseDouble(
                            line.substring("Percentage: ".length()).trim()
                    );

                    totalPercentage += percentage;
                    percentageCount++;

                    if (percentage > highestPercentage) {
                        highestPercentage = percentage;
                    }
                }

                if (line.equals("Result: Pass")) {
                    passCount++;
                }

                if (line.equals("Result: Fail")) {
                    failCount++;
                }
            }

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}