import java.io.File;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.Scanner;

public class DSATracker {

    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        File file = new File("dsa_progress.txt");

        // Three simple ArrayLists to store problem name, topic, and difficulty
        ArrayList<String> names = new ArrayList<>();
        ArrayList<String> topics = new ArrayList<>();
        ArrayList<String> levels = new ArrayList<>();

        // Load old records if the text file already exists
        if (file.exists()) {
            Scanner fileReader = new Scanner(file);
            while (fileReader.hasNextLine()) {
                String line = fileReader.nextLine();
                String[] parts = line.split(" - ");
                if (parts.length == 3) {
                    names.add(parts[0]);
                    topics.add(parts[1]);
                    levels.add(parts[2]);
                }
            }
            fileReader.close();
        }

        System.out.println("=== My DSA Practice Tracker ===");

        while (true) {
            System.out.println("\n1. Add Solved Problem");
            System.out.println("2. View All Solved Problems");
            System.out.println("3. Count Problems by Topic");
            System.out.println("4. Edit a Problem Name");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // clear enter key

            if (choice == 1) {
                System.out.print("Problem Name: ");
                String name = sc.nextLine();

                System.out.print("Topic (Arrays / Strings / Loops): ");
                String topic = sc.nextLine();

                System.out.print("Difficulty (Easy / Medium / Hard): ");
                String level = sc.nextLine();

                names.add(name);
                topics.add(topic);
                levels.add(level);

                FileWriter writer = new FileWriter(file, true);
                writer.write(name + " - " + topic + " - " + level + "\n");
                writer.close();

                System.out.println("Saved!");

            } else if (choice == 2) {
                System.out.println("\nTotal Solved: " + names.size());
                for (int i = 0; i < names.size(); i++) {
                    System.out.println((i + 1) + ". " + names.get(i) + " [" + topics.get(i) + " - " + levels.get(i) + "]");
                }

            } else if (choice == 3) {
                System.out.print("Enter topic to count: ");
                String searchTopic = sc.nextLine();
                int count = 0;

                for (int i = 0; i < topics.size(); i++) {
                    if (topics.get(i).equalsIgnoreCase(searchTopic)) {
                        count++;
                    }
                }
                System.out.println("Problems solved in " + searchTopic + ": " + count);

            } else if (choice == 4) {
                if (names.isEmpty()) {
                    System.out.println("No problems to edit yet!");
                    continue;
                }
                for (int i = 0; i < names.size(); i++) {
                    System.out.println((i + 1) + ". " + names.get(i));
                }
                System.out.print("Enter problem number to rename: ");
                int num = sc.nextInt();
                sc.nextLine();

                if (num >= 1 && num <= names.size()) {
                    System.out.print("Enter corrected name: ");
                    String newName = sc.nextLine();
                    names.set(num - 1, newName);

                    // Rewrite the file with the updated list
                    FileWriter writer = new FileWriter(file, false);
                    for (int i = 0; i < names.size(); i++) {
                        writer.write(names.get(i) + " - " + topics.get(i) + " - " + levels.get(i) + "\n");
                    }
                    writer.close();
                    System.out.println("Updated successfully!");
                } else {
                    System.out.println("Invalid number.");
                }

            } else if (choice == 5) {
                System.out.println("Goodbye!");
                break;

            } else {
                System.out.println("Wrong choice, try again.");
            }
        }

        sc.close();
    }
}