package fundamentals.task_27;

import java.io.*;
import java.util.Scanner;

public class FeedbackManagementSystem {

    private static final String FILE_PATH =
            "src/fundamentals/task_27/customer_feedback.txt";

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of feedback records: ");

        int numberOfRecords;

        try {
            numberOfRecords = Integer.parseInt(sc.nextLine());

            if (numberOfRecords <= 0) {
                System.out.println("Enter a positive number.");
                return;
            }

        } catch (NumberFormatException e) {
            System.out.println("Invalid record count.");
            return;
        }

        CustomerFeedback[] feedbacks =
                collectFeedback(sc, numberOfRecords);

        if (feedbacks == null) {
            System.out.println("Feedback collection unsuccessful.");
            return;
        }

        writeFeedbackToFile(feedbacks);

        readFeedbackFromFile();

        // calculate average rating by using data from file
        calculateAverageRatingFromFile();
    }

    private static CustomerFeedback[] collectFeedback(
            Scanner sc, int numberOfRecords) {

        CustomerFeedback[] feedbacks =
                new CustomerFeedback[numberOfRecords];

        for (int i = 0; i < feedbacks.length; i++) {

            try {
                System.out.println("\nFeedback Form " + (i + 1));

                System.out.print("Feedback ID: ");
                int id = Integer.parseInt(sc.nextLine());

                System.out.print("Customer Name: ");
                String name = sc.nextLine();

                System.out.print("Feedback Message: ");
                String message = sc.nextLine();

                System.out.print("Rating (1-5): ");
                int rating = Integer.parseInt(sc.nextLine());

                feedbacks[i] =
                        new CustomerFeedback(id, name, message, rating);

            } catch (IllegalArgumentException e) {
                System.out.println("Invalid feedback: " + e.getMessage());
                return null;
            }
        }

        return feedbacks;
    }

    private static void writeFeedbackToFile(
            CustomerFeedback[] feedbacks) {

        try (BufferedWriter writer =
                     new BufferedWriter(new FileWriter(FILE_PATH))) {

            writer.write("CUSTOMER FEEDBACK RECORDS");
            writer.newLine();

            for (CustomerFeedback feedback : feedbacks) {
                writer.write(feedback.displayFeedbackDetails());
                writer.newLine();
            }

            System.out.println("\nFeedback successfully saved.");

        } catch (IOException e) {
            System.out.println("File writing error: " + e.getMessage());
        }
    }

    private static void readFeedbackFromFile() {

        System.out.println("\n========== SAVED FEEDBACK ==========");

        try (BufferedReader reader =
                     new BufferedReader(new FileReader(FILE_PATH))) {

            String line;

            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }

        } catch (IOException e) {
            System.out.println("File reading error: " + e.getMessage());
        }
    }

    private static void calculateAverageRatingFromFile() {

        int totalRating = 0;
        int ratingCount = 0;

        try (BufferedReader reader =
                     new BufferedReader(new FileReader(FILE_PATH))) {

            String line;

            while ((line = reader.readLine()) != null) {

                if (line.startsWith("Rating:")) {

                    int rating = Integer.parseInt(
                            line.substring("Rating:".length()).trim()
                    );

                    totalRating += rating;
                    ratingCount++;
                }
            }

            if (ratingCount > 0) {

                double averageRating =
                        (double) totalRating / ratingCount;

                System.out.printf(
                        "%nAverage Customer Rating: %.2f/5%n",
                        averageRating
                );

            } else {
                System.out.println("No valid ratings found.");
            }

        } catch (IOException | NumberFormatException e) {
            System.out.println("Error calculating average: " + e.getMessage());
        }
    }
}