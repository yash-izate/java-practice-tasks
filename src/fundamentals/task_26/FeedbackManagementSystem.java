package fundamentals.task_26;

import java.io.*;
import java.util.Scanner;

public class FeedbackManagementSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter feedback records you want to enter: ");
        int numOfRecords = sc.nextInt();

        if (numOfRecords <= 0) {
            System.out.println("Enter a positive number of records.");
            return;
        }

        CustomerFeedback[] customerFeedbacks = new CustomerFeedback[numOfRecords];
        for (int i = 0; i < customerFeedbacks.length; i++) {
            System.out.println("=============== Feedback Form " + (i + 1) + " ===============");
            System.out.print("Enter feedback id: ");
            int feedbackId = sc.nextInt();
            sc.nextLine();
            System.out.print("Enter customer name: ");
            String customerName = sc.nextLine();
            System.out.print("Enter feedback message: ");
            String feedbackMessage = sc.nextLine();
            System.out.print("Enter rating: ");
            int rating = sc.nextInt();
            sc.nextLine();

            customerFeedbacks[i] = new CustomerFeedback(feedbackId, customerName, feedbackMessage, rating);
        }

        System.out.println("================ WRITE FEEDBACK RECORDS TO FILE ================");
        try (BufferedWriter writer =
                     new BufferedWriter(new FileWriter("src/fundamentals/task_26/customer_feedback.txt"))) {

            writer.write("=============== FEEDBACK RECORDS ===============");
            writer.newLine();

            for (CustomerFeedback customerFeedback : customerFeedbacks) {
                writer.write(customerFeedback.displayFeedbackDetails());
                writer.newLine();
            }

            System.out.println("Successfully Written!");

        } catch (IOException e) {
            System.out.println("Write File Error: " + e.getMessage());
        }

        System.out.println("================ READ FEEDBACK RECORDS FROM FILE ================");
        try (BufferedReader reader = new BufferedReader(new FileReader("src/fundamentals/task_26/customer_feedback" +
                ".txt"))) {

            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }

        } catch (IOException e) {
            System.out.println("Read File Error: " + e.getMessage());
        }
    }
}