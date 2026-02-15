# Module 6: File Handling and Exceptions

Learn how to work with files and handle errors gracefully in your Java programs.

## File Handling

### Reading Files

#### Using Scanner

```java
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class ReadFileExample {
    public static void main(String[] args) {
        try {
            File file = new File("data.txt");
            Scanner scanner = new Scanner(file);
            
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                System.out.println(line);
            }
            
            scanner.close();
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + e.getMessage());
        }
    }
}
```

#### Using BufferedReader

```java
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class BufferedReaderExample {
    public static void main(String[] args) {
        try (BufferedReader reader = new BufferedReader(new FileReader("data.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
}
```

### Writing Files

#### Using FileWriter

```java
import java.io.FileWriter;
import java.io.IOException;

public class WriteFileExample {
    public static void main(String[] args) {
        try {
            FileWriter writer = new FileWriter("output.txt");
            writer.write("Hello, World!\n");
            writer.write("This is a new line.\n");
            writer.close();
            System.out.println("File written successfully");
        } catch (IOException e) {
            System.out.println("Error writing file: " + e.getMessage());
        }
    }
}
```

#### Appending to Files

```java
import java.io.FileWriter;
import java.io.IOException;

public class AppendFileExample {
    public static void main(String[] args) {
        try {
            FileWriter writer = new FileWriter("output.txt", true);  // true = append mode
            writer.write("Appended line\n");
            writer.close();
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
```

#### Using PrintWriter

```java
import java.io.PrintWriter;
import java.io.IOException;

public class PrintWriterExample {
    public static void main(String[] args) {
        try {
            PrintWriter writer = new PrintWriter("data.txt");
            
            writer.println("Name: Leandro");
            writer.println("Age: 25");
            writer.printf("Score: %.2f\n", 95.5);
            
            writer.close();
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
```

### File Operations

#### Checking File Properties

```java
import java.io.File;

public class FileInfo {
    public static void main(String[] args) {
        File file = new File("data.txt");
        
        if (file.exists()) {
            System.out.println("File exists");
            System.out.println("File name: " + file.getName());
            System.out.println("Absolute path: " + file.getAbsolutePath());
            System.out.println("File size: " + file.length() + " bytes");
            System.out.println("Can read: " + file.canRead());
            System.out.println("Can write: " + file.canWrite());
            System.out.println("Is directory: " + file.isDirectory());
            System.out.println("Is file: " + file.isFile());
        } else {
            System.out.println("File does not exist");
        }
    }
}
```

#### Creating and Deleting Files

```java
import java.io.File;
import java.io.IOException;

public class FileOperations {
    public static void main(String[] args) {
        File file = new File("test.txt");
        
        // Create file
        try {
            if (file.createNewFile()) {
                System.out.println("File created: " + file.getName());
            } else {
                System.out.println("File already exists");
            }
        } catch (IOException e) {
            System.out.println("Error creating file");
        }
        
        // Delete file
        if (file.delete()) {
            System.out.println("File deleted");
        } else {
            System.out.println("Failed to delete file");
        }
    }
}
```

#### Working with Directories

```java
import java.io.File;

public class DirectoryOperations {
    public static void main(String[] args) {
        File dir = new File("myFolder");
        
        // Create directory
        if (dir.mkdir()) {
            System.out.println("Directory created");
        }
        
        // Create nested directories
        File nestedDir = new File("parent/child/grandchild");
        if (nestedDir.mkdirs()) {
            System.out.println("Nested directories created");
        }
        
        // List files in directory
        File folder = new File(".");
        String[] files = folder.list();
        
        System.out.println("Files in current directory:");
        for (String file : files) {
            System.out.println(file);
        }
        
        // Delete directory (must be empty)
        if (dir.delete()) {
            System.out.println("Directory deleted");
        }
    }
}
```

## Exception Handling

Exceptions are runtime errors that disrupt the normal flow of a program.

### Try-Catch Block

```java
public class ExceptionExample {
    public static void main(String[] args) {
        try {
            int result = 10 / 0;  // ArithmeticException
            System.out.println(result);
        } catch (ArithmeticException e) {
            System.out.println("Error: Cannot divide by zero");
            System.out.println("Message: " + e.getMessage());
        }
        
        System.out.println("Program continues...");
    }
}
```

### Multiple Catch Blocks

```java
import java.util.Scanner;

public class MultipleCatch {
    public static void main(String[] args) {
        try {
            Scanner scanner = new Scanner(System.in);
            System.out.print("Enter a number: ");
            int num = scanner.nextInt();
            
            int[] array = {1, 2, 3};
            System.out.println(array[num]);
            
            int result = 100 / num;
            System.out.println("Result: " + result);
            
        } catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array index out of bounds");
        } catch (Exception e) {
            System.out.println("General error: " + e.getMessage());
        }
    }
}
```

### Finally Block

The `finally` block always executes, whether an exception occurs or not:

```java
import java.io.FileWriter;
import java.io.IOException;

public class FinallyExample {
    public static void main(String[] args) {
        FileWriter writer = null;
        
        try {
            writer = new FileWriter("output.txt");
            writer.write("Hello, World!");
            System.out.println("File written");
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            System.out.println("Finally block executed");
            try {
                if (writer != null) {
                    writer.close();
                }
            } catch (IOException e) {
                System.out.println("Error closing file");
            }
        }
    }
}
```

### Try-With-Resources (Automatic Resource Management)

```java
import java.io.FileWriter;
import java.io.IOException;

public class TryWithResources {
    public static void main(String[] args) {
        // Resources are automatically closed
        try (FileWriter writer = new FileWriter("output.txt")) {
            writer.write("Hello, World!");
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
        // writer.close() is called automatically
    }
}
```

### Throwing Exceptions

```java
public class ThrowExample {
    public static void checkAge(int age) {
        if (age < 18) {
            throw new IllegalArgumentException("Age must be 18 or above");
        }
        System.out.println("Access granted");
    }
    
    public static void main(String[] args) {
        try {
            checkAge(15);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
```

### Throws Keyword

```java
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class ThrowsExample {
    // Declare that this method might throw an exception
    public static void readFile(String filename) throws FileNotFoundException {
        File file = new File(filename);
        Scanner scanner = new Scanner(file);
        // ... read file
        scanner.close();
    }
    
    public static void main(String[] args) {
        try {
            readFile("data.txt");
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + e.getMessage());
        }
    }
}
```

## Exception Hierarchy

```
Throwable
├── Error (System errors - shouldn't catch)
└── Exception
    ├── RuntimeException (Unchecked exceptions)
    │   ├── NullPointerException
    │   ├── ArrayIndexOutOfBoundsException
    │   ├── ArithmeticException
    │   └── IllegalArgumentException
    └── IOException (Checked exceptions)
        ├── FileNotFoundException
        └── EOFException
```

### Common Exceptions

| Exception | Description |
|-----------|-------------|
| `NullPointerException` | Accessing method/property of null object |
| `ArrayIndexOutOfBoundsException` | Array index out of range |
| `ArithmeticException` | Arithmetic error (e.g., divide by zero) |
| `NumberFormatException` | Invalid number format conversion |
| `FileNotFoundException` | File not found |
| `IOException` | General I/O error |
| `IllegalArgumentException` | Invalid method argument |

## Custom Exceptions

```java
// Custom exception class
class InsufficientFundsException extends Exception {
    public InsufficientFundsException(String message) {
        super(message);
    }
}

class BankAccount {
    private double balance;
    
    public BankAccount(double balance) {
        this.balance = balance;
    }
    
    public void withdraw(double amount) throws InsufficientFundsException {
        if (amount > balance) {
            throw new InsufficientFundsException(
                "Insufficient funds. Balance: $" + balance + ", Requested: $" + amount
            );
        }
        balance -= amount;
        System.out.println("Withdrawn: $" + amount);
    }
    
    public double getBalance() {
        return balance;
    }
}

public class CustomExceptionExample {
    public static void main(String[] args) {
        BankAccount account = new BankAccount(500);
        
        try {
            account.withdraw(600);
        } catch (InsufficientFundsException e) {
            System.out.println("Error: " + e.getMessage());
        }
        
        System.out.println("Current balance: $" + account.getBalance());
    }
}
```

## Practical Example: Student Data Manager

```java
import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

class Student {
    String name;
    int age;
    double gpa;
    
    public Student(String name, int age, double gpa) {
        this.name = name;
        this.age = age;
        this.gpa = gpa;
    }
    
    @Override
    public String toString() {
        return name + "," + age + "," + gpa;
    }
}

public class StudentDataManager {
    private static final String FILENAME = "students.txt";
    
    public static void saveStudent(Student student) throws IOException {
        try (FileWriter writer = new FileWriter(FILENAME, true)) {
            writer.write(student.toString() + "\n");
        }
    }
    
    public static ArrayList<Student> loadStudents() throws IOException {
        ArrayList<Student> students = new ArrayList<>();
        File file = new File(FILENAME);
        
        if (!file.exists()) {
            return students;
        }
        
        try (BufferedReader reader = new BufferedReader(new FileReader(FILENAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 3) {
                    String name = parts[0];
                    int age = Integer.parseInt(parts[1]);
                    double gpa = Double.parseDouble(parts[2]);
                    students.add(new Student(name, age, gpa));
                }
            }
        }
        
        return students;
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        while (true) {
            System.out.println("\n1. Add student");
            System.out.println("2. View all students");
            System.out.println("3. Exit");
            System.out.print("Choice: ");
            
            int choice = scanner.nextInt();
            scanner.nextLine();
            
            if (choice == 3) break;
            
            try {
                if (choice == 1) {
                    System.out.print("Name: ");
                    String name = scanner.nextLine();
                    System.out.print("Age: ");
                    int age = scanner.nextInt();
                    System.out.print("GPA: ");
                    double gpa = scanner.nextDouble();
                    
                    Student student = new Student(name, age, gpa);
                    saveStudent(student);
                    System.out.println("Student saved!");
                    
                } else if (choice == 2) {
                    ArrayList<Student> students = loadStudents();
                    if (students.isEmpty()) {
                        System.out.println("No students found");
                    } else {
                        for (Student s : students) {
                            System.out.println("Name: " + s.name + ", Age: " + s.age + ", GPA: " + s.gpa);
                        }
                    }
                }
            } catch (IOException e) {
                System.out.println("File error: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        
        scanner.close();
    }
}
```

## Best Practices

1. **Always close resources**: Use try-with-resources when possible
2. **Be specific**: Catch specific exceptions before general ones
3. **Don't swallow exceptions**: At minimum, log the error
4. **Use meaningful messages**: Help debug by providing context
5. **Clean up in finally**: Release resources even if exceptions occur
6. **Don't catch Error**: System errors shouldn't be caught
7. **Validate input**: Check for potential errors before they occur

## Practice Exercises

1. Create a program that counts words in a text file
2. Build a simple note-taking app that saves to a file
3. Write a program that copies content from one file to another
4. Create a configuration file reader/writer
5. Build a simple log file analyzer
6. Implement a CSV file parser
7. Create a backup system for text files

## Course Completion

Congratulations! You've completed the Java Fundamentals course. You should now have a solid understanding of:
- Java basics and syntax
- Control flow and loops
- Object-Oriented Programming
- Data structures and collections
- File handling and exceptions

### Next Steps

- Build projects to practice your skills
- Explore advanced topics (multithreading, networking, databases)
- Learn Java frameworks (Spring, Hibernate)
- Contribute to open-source Java projects

---

**Resources:**
- [Java File I/O](https://docs.oracle.com/javase/tutorial/essential/io/)
- [Exception Handling](https://docs.oracle.com/javase/tutorial/essential/exceptions/)
- [Try-With-Resources](https://docs.oracle.com/javase/tutorial/essential/exceptions/tryResourceClose.html)
