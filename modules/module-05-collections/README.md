# Module 5: Data Structures and Collections

Java provides powerful data structures to store and manipulate groups of data. This module covers arrays and the Java Collections Framework.

## Arrays

Arrays are fixed-size containers that hold elements of the same type.

### Single-Dimensional Arrays

```java
// Declaration
int[] numbers;
String[] names;

// Initialization
numbers = new int[5];  // Array of 5 integers (default: 0)
names = new String[3]; // Array of 3 strings (default: null)

// Declaration + Initialization
int[] scores = {95, 87, 92, 78, 85};
String[] fruits = {"Apple", "Banana", "Orange"};

// Accessing elements (0-indexed)
System.out.println(scores[0]);  // 95
System.out.println(fruits[2]);  // Orange

// Modifying elements
scores[1] = 90;
fruits[0] = "Mango";

// Array length
System.out.println(scores.length);  // 5
```

### Iterating Over Arrays

```java
int[] numbers = {10, 20, 30, 40, 50};

// Traditional for loop
for (int i = 0; i < numbers.length; i++) {
    System.out.println(numbers[i]);
}

// Enhanced for loop (for-each)
for (int num : numbers) {
    System.out.println(num);
}
```

### Multi-Dimensional Arrays

```java
// 2D Array (matrix)
int[][] matrix = {
    {1, 2, 3},
    {4, 5, 6},
    {7, 8, 9}
};

// Accessing elements
System.out.println(matrix[0][1]);  // 2
System.out.println(matrix[2][2]);  // 9

// Iterating 2D array
for (int i = 0; i < matrix.length; i++) {
    for (int j = 0; j < matrix[i].length; j++) {
        System.out.print(matrix[i][j] + " ");
    }
    System.out.println();
}

// 3D Array
int[][][] cube = new int[3][3][3];
```

### Common Array Operations

```java
import java.util.Arrays;

int[] numbers = {5, 2, 8, 1, 9};

// Sorting
Arrays.sort(numbers);
System.out.println(Arrays.toString(numbers));  // [1, 2, 5, 8, 9]

// Searching (binary search - array must be sorted)
int index = Arrays.binarySearch(numbers, 5);
System.out.println(index);  // 2

// Copying arrays
int[] copy = Arrays.copyOf(numbers, numbers.length);
int[] partial = Arrays.copyOfRange(numbers, 1, 4);  // [2, 5, 8]

// Filling array
int[] filled = new int[5];
Arrays.fill(filled, 10);  // [10, 10, 10, 10, 10]

// Comparing arrays
int[] arr1 = {1, 2, 3};
int[] arr2 = {1, 2, 3};
boolean equal = Arrays.equals(arr1, arr2);  // true
```

## ArrayList

ArrayList is a resizable array implementation. Unlike arrays, it can grow and shrink dynamically.

### Creating and Using ArrayList

```java
import java.util.ArrayList;

// Create ArrayList
ArrayList<String> names = new ArrayList<>();

// Adding elements
names.add("Alice");
names.add("Bob");
names.add("Charlie");

// Add at specific index
names.add(1, "David");  // Insert at index 1

// Getting elements
String first = names.get(0);  // Alice
String second = names.get(1); // David

// Size
int size = names.size();  // 4

// Checking if empty
boolean isEmpty = names.isEmpty();  // false

// Contains
boolean hasBob = names.contains("Bob");  // true

// Removing elements
names.remove("Bob");           // Remove by value
names.remove(0);               // Remove by index

// Modifying elements
names.set(0, "Eve");  // Replace element at index 0

// Clear all elements
names.clear();
```

### ArrayList with Different Types

```java
// Integer ArrayList
ArrayList<Integer> numbers = new ArrayList<>();
numbers.add(10);
numbers.add(20);
numbers.add(30);

// Double ArrayList
ArrayList<Double> prices = new ArrayList<>();
prices.add(19.99);
prices.add(29.99);

// Custom object ArrayList
ArrayList<Person> people = new ArrayList<>();
people.add(new Person("John", 25));
people.add(new Person("Jane", 30));
```

### Iterating ArrayList

```java
ArrayList<String> fruits = new ArrayList<>();
fruits.add("Apple");
fruits.add("Banana");
fruits.add("Orange");

// For loop
for (int i = 0; i < fruits.size(); i++) {
    System.out.println(fruits.get(i));
}

// Enhanced for loop
for (String fruit : fruits) {
    System.out.println(fruit);
}

// forEach with lambda (Java 8+)
fruits.forEach(fruit -> System.out.println(fruit));
```

### ArrayList Methods

```java
ArrayList<Integer> numbers = new ArrayList<>();
numbers.add(5);
numbers.add(10);
numbers.add(15);
numbers.add(10);

// Find index
int index = numbers.indexOf(10);      // 1 (first occurrence)
int lastIndex = numbers.lastIndexOf(10);  // 3 (last occurrence)

// Sublist
ArrayList<Integer> subList = new ArrayList<>(numbers.subList(1, 3));  // [10, 15]

// Convert to array
Integer[] array = numbers.toArray(new Integer[0]);

// Sort (requires Collections class)
Collections.sort(numbers);

// Reverse
Collections.reverse(numbers);

// Shuffle
Collections.shuffle(numbers);
```

## HashMap

HashMap stores key-value pairs. Keys are unique, and each key maps to one value.

### Creating and Using HashMap

```java
import java.util.HashMap;

// Create HashMap
HashMap<String, Integer> ages = new HashMap<>();

// Adding key-value pairs
ages.put("Alice", 25);
ages.put("Bob", 30);
ages.put("Charlie", 22);

// Getting values
int aliceAge = ages.get("Alice");  // 25

// Check if key exists
boolean hasBob = ages.containsKey("Bob");  // true

// Check if value exists
boolean hasAge30 = ages.containsValue(30);  // true

// Size
int size = ages.size();  // 3

// Removing
ages.remove("Bob");

// Get with default value
int age = ages.getOrDefault("David", 0);  // 0 (David not found)

// Replace value
ages.replace("Alice", 26);

// Clear all
ages.clear();
```

### Iterating HashMap

```java
HashMap<String, Integer> scores = new HashMap<>();
scores.put("Math", 95);
scores.put("Science", 88);
scores.put("History", 92);

// Iterate over keys
for (String subject : scores.keySet()) {
    System.out.println(subject + ": " + scores.get(subject));
}

// Iterate over values
for (Integer score : scores.values()) {
    System.out.println(score);
}

// Iterate over entries
for (Map.Entry<String, Integer> entry : scores.entrySet()) {
    System.out.println(entry.getKey() + " = " + entry.getValue());
}

// forEach with lambda (Java 8+)
scores.forEach((subject, score) -> 
    System.out.println(subject + ": " + score)
);
```

### HashMap with Custom Objects

```java
public class Student {
    String name;
    int id;
    
    public Student(String name, int id) {
        this.name = name;
        this.id = id;
    }
}

// Using Student ID as key
HashMap<Integer, Student> students = new HashMap<>();
students.put(101, new Student("Alice", 101));
students.put(102, new Student("Bob", 102));

// Retrieve student by ID
Student student = students.get(101);
System.out.println(student.name);  // Alice
```

## Other Useful Collections

### LinkedList

```java
import java.util.LinkedList;

LinkedList<String> list = new LinkedList<>();

// Add elements
list.add("First");
list.addFirst("New First");  // Add at beginning
list.addLast("Last");        // Add at end

// Remove
list.removeFirst();
list.removeLast();

// Peek (view without removing)
String first = list.peekFirst();
String last = list.peekLast();
```

### HashSet (Unique elements only)

```java
import java.util.HashSet;

HashSet<String> set = new HashSet<>();

// Add elements
set.add("Apple");
set.add("Banana");
set.add("Apple");  // Duplicate - won't be added

System.out.println(set.size());  // 2 (duplicates removed)

// Check if contains
boolean hasApple = set.contains("Apple");  // true

// Remove
set.remove("Banana");

// Iterate
for (String item : set) {
    System.out.println(item);
}
```

### TreeMap (Sorted by keys)

```java
import java.util.TreeMap;

TreeMap<String, Integer> map = new TreeMap<>();
map.put("Charlie", 22);
map.put("Alice", 25);
map.put("Bob", 30);

// Keys are automatically sorted
for (String name : map.keySet()) {
    System.out.println(name);  // Alice, Bob, Charlie
}
```

## Practical Examples

### Example 1: Student Grade Manager

```java
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class GradeManager {
    public static void main(String[] args) {
        HashMap<String, ArrayList<Integer>> studentGrades = new HashMap<>();
        Scanner scanner = new Scanner(System.in);
        
        while (true) {
            System.out.println("\n1. Add grade");
            System.out.println("2. View grades");
            System.out.println("3. Calculate average");
            System.out.println("4. Exit");
            System.out.print("Choice: ");
            
            int choice = scanner.nextInt();
            scanner.nextLine();  // Consume newline
            
            if (choice == 4) break;
            
            System.out.print("Student name: ");
            String name = scanner.nextLine();
            
            switch (choice) {
                case 1:
                    System.out.print("Grade: ");
                    int grade = scanner.nextInt();
                    
                    if (!studentGrades.containsKey(name)) {
                        studentGrades.put(name, new ArrayList<>());
                    }
                    studentGrades.get(name).add(grade);
                    System.out.println("Grade added!");
                    break;
                    
                case 2:
                    if (studentGrades.containsKey(name)) {
                        System.out.println("Grades: " + studentGrades.get(name));
                    } else {
                        System.out.println("Student not found");
                    }
                    break;
                    
                case 3:
                    if (studentGrades.containsKey(name)) {
                        ArrayList<Integer> grades = studentGrades.get(name);
                        double sum = 0;
                        for (int g : grades) {
                            sum += g;
                        }
                        double average = sum / grades.size();
                        System.out.println("Average: " + average);
                    } else {
                        System.out.println("Student not found");
                    }
                    break;
            }
        }
        
        scanner.close();
    }
}
```

### Example 2: Word Frequency Counter

```java
import java.util.HashMap;
import java.util.Scanner;

public class WordCounter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Enter a sentence:");
        String sentence = scanner.nextLine();
        
        // Split into words
        String[] words = sentence.toLowerCase().split("\\s+");
        
        // Count frequencies
        HashMap<String, Integer> wordCount = new HashMap<>();
        
        for (String word : words) {
            wordCount.put(word, wordCount.getOrDefault(word, 0) + 1);
        }
        
        // Display results
        System.out.println("\nWord frequencies:");
        for (Map.Entry<String, Integer> entry : wordCount.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
        
        scanner.close();
    }
}
```

## Collections Utility Methods

```java
import java.util.Collections;
import java.util.ArrayList;

ArrayList<Integer> numbers = new ArrayList<>();
numbers.add(5);
numbers.add(2);
numbers.add(8);
numbers.add(1);

// Sort
Collections.sort(numbers);           // [1, 2, 5, 8]

// Reverse
Collections.reverse(numbers);        // [8, 5, 2, 1]

// Shuffle
Collections.shuffle(numbers);        // Random order

// Max/Min
int max = Collections.max(numbers);
int min = Collections.min(numbers);

// Frequency
int count = Collections.frequency(numbers, 5);

// Replace all
Collections.replaceAll(numbers, 5, 10);  // Replace 5 with 10
```

## Practice Exercises

1. Create a contact book using HashMap (name → phone number)
2. Build a to-do list application using ArrayList
3. Write a program to find duplicate elements in an array
4. Create an inventory system using HashMap and custom objects
5. Implement a simple phonebook with add, search, and delete operations
6. Build a shopping cart system using ArrayList of Product objects
7. Create a program that removes duplicates from an ArrayList

## Next Steps

Move on to **Module 6: File Handling and Exceptions** to learn about:
- Reading and writing files
- Exception handling
- Try-catch-finally blocks
- Custom exceptions

---

**Resources:**
- [Java Arrays](https://docs.oracle.com/javase/tutorial/java/nutsandbolts/arrays.html)
- [Java Collections Framework](https://docs.oracle.com/javase/tutorial/collections/)
- [ArrayList Documentation](https://docs.oracle.com/javase/8/docs/api/java/util/ArrayList.html)
- [HashMap Documentation](https://docs.oracle.com/javase/8/docs/api/java/util/HashMap.html)
