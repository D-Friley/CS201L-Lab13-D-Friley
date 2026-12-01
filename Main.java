import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;

public class Main {

    public static void main(String[] args) throws FileNotFoundException {

        System.out.println("Complete Lab 14: My Roller Coaster");

        // Read the input file
        Scanner input = new Scanner(new File("riders.txt"));

        // Read train capacity
        int capacity = input.nextInt();

        // Create the queue
        MyQueue<GroupInfo> queue = new MyQueue<>();

        // Load all groups into the queue
        while (input.hasNextInt()) {

            int id = input.nextInt();
            int count = input.nextInt();

            GroupInfo group = new GroupInfo(id, count);

            queue.enqueue(group);
        }

        input.close();

        // Print column headers
        System.out.println();

        System.out.printf("%-15s %-15s %s%n",
                          "Train Number",
                          "Rider Count",
                          "Group ID-Count");

        // Process the queue
        int trainID = 1;

        while (!queue.isEmpty()) {

            int trainCount = 0;
            String groups = "";

            // Load groups while they fit
            while (!queue.isEmpty() &&
                   trainCount + queue.peek().getGroupCount() <= capacity) {

                GroupInfo group = queue.dequeue();

                trainCount += group.getGroupCount();

                // Separate groups with commas
                if (groups.length() > 0) {
                    groups += ", ";
                }

                groups += group.getGroupID() + "-" +
                          group.getGroupCount();
            }

            // Print aligned columns
            System.out.printf("%-15d %-15d %s%n",
                              trainID,
                              trainCount,
                              groups);

            trainID++;
        }
    }
}

