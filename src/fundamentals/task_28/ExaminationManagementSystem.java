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

        // calculate avg percentage
        calculateAveragePercentage();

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
            sc.close();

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

    public static void calculateAveragePercentage() throws FileNotFoundException {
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
}