
/************************************************************
 * File Manager - Read/Write Operations
 * Course: Java Fundamentals  
 * Project 3: Simple file management with exception handling
 ************************************************************/

import java.io.*;
import java.util.Scanner;

public class FileManager {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== File Manager =====");
            System.out.println("1. Write to file");
            System.out.println("2. Read from file");
            System.out.println("3. Append to file");
            System.out.println("4. Delete file");
            System.out.println("5. Exit");
            System.out.print("Choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            if (choice == 5) {
                System.out.println("Goodbye!");
                break;
            }

            System.out.print("Enter filename: ");
            String filename = scanner.nextLine();

            try {
                switch (choice) {
                    case 1:
                        writeFile(filename, scanner);
                        break;
                    case 2:
                        readFile(filename);
                        break;
                    case 3:
                        appendFile(filename, scanner);
                        break;
                    case 4:
                        deleteFile(filename);
                        break;
                    default:
                        System.out.println("Invalid option!");
                }
            } catch (IOException e) {
                System.out.println("File error: " + e.getMessage());
            }
        }

        scanner.close();
    }

    public static void writeFile(String filename, Scanner scanner) throws IOException {
        System.out.print("Enter content to write: ");
        String content = scanner.nextLine();

        FileWriter writer = new FileWriter(filename);
        writer.write(content);
        writer.close();

        System.out.println("File written successfully!");
    }

    public static void readFile(String filename) throws IOException {
        File file = new File(filename);

        if (!file.exists()) {
            System.out.println("File does not exist!");
            return;
        }

        BufferedReader reader = new BufferedReader(new FileReader(filename));
        String line;

        System.out.println("\n----- File Content -----");
        while ((line = reader.readLine()) != null) {
            System.out.println(line);
        }
        System.out.println("------------------------");

        reader.close();
    }

    public static void appendFile(String filename, Scanner scanner) throws IOException {
        System.out.print("Enter content to append: ");
        String content = scanner.nextLine();

        FileWriter writer = new FileWriter(filename, true);
        writer.write(content + "\n");
        writer.close();

        System.out.println("Content appended successfully!");
    }

    public static void deleteFile(String filename) {
        File file = new File(filename);

        if (file.delete()) {
            System.out.println("File deleted successfully!");
        } else {
            System.out.println("Failed to delete file or file does not exist!");
        }
    }
}
