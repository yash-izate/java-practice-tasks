package fundamentals.task_25;

import java.io.FileWriter;
import java.io.IOException;

public class FileWritingExample {

    public static void main(String[] args) {

        try {
            FileWriter writer = new FileWriter("src/fundamentals/task_25/customer_feedback_FW.txt");

            writer.write("Hello Java I/O");

            writer.close();

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}