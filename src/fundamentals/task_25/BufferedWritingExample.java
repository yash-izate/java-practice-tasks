package fundamentals.task_25;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class BufferedWritingExample {

    public static void main(String[] args) {

        try {
            FileWriter fileWriter =
                    new FileWriter("src/fundamentals/task_25/customer_feedback_BW.txt");

            BufferedWriter writer =
                    new BufferedWriter(fileWriter);

            writer.write("Customer Name: Rahul");
            writer.newLine();

            writer.write("Rating: 5");
            writer.newLine();

            writer.close();

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}