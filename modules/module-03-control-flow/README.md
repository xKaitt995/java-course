# Module 3: Control Flow

Control flow statements allow you to control the execution path of your program based on conditions and loops.

## Conditional Statements

### If Statement

```java
int age = 18;

if (age >= 18) {
    System.out.println("You are an adult");
}
```

### If-Else Statement

```java
int score = 75;

if (score >= 60) {
    System.out.println("You passed!");
} else {
    System.out.println("You failed.");
}
```

### If-Else-If Ladder

```java
int score = 85;

if (score >= 90) {
    System.out.println("Grade: A");
} else if (score >= 80) {
    System.out.println("Grade: B");
} else if (score >= 70) {
    System.out.println("Grade: C");
} else if (score >= 60) {
    System.out.println("Grade: D");
} else {
    System.out.println("Grade: F");
}
```

### Nested If Statements

```java
int age = 20;
boolean hasLicense = true;

if (age >= 18) {
    if (hasLicense) {
        System.out.println("You can drive");
    } else {
        System.out.println("You need a license");
    }
} else {
    System.out.println("You're too young to drive");
}
```

### Ternary Operator

Short form of if-else:

```java
// Syntax: condition ? valueIfTrue : valueIfFalse

int age = 20;
String status = (age >= 18) ? "Adult" : "Minor";
System.out.println(status);  // "Adult"

// More examples
int a = 10, b = 20;
int max = (a > b) ? a : b;  // 20

String result = (score >= 60) ? "Pass" : "Fail";
```

## Switch Statement

Used when you have multiple possible values for a variable:

```java
int day = 3;
String dayName;

switch (day) {
    case 1:
        dayName = "Monday";
        break;
    case 2:
        dayName = "Tuesday";
        break;
    case 3:
        dayName = "Wednesday";
        break;
    case 4:
        dayName = "Thursday";
        break;
    case 5:
        dayName = "Friday";
        break;
    case 6:
        dayName = "Saturday";
        break;
    case 7:
        dayName = "Sunday";
        break;
    default:
        dayName = "Invalid day";
        break;
}

System.out.println(dayName);  // "Wednesday"
```

### Switch with Strings

```java
String month = "January";

switch (month) {
    case "December":
    case "January":
    case "February":
        System.out.println("Winter");
        break;
    case "March":
    case "April":
    case "May":
        System.out.println("Spring");
        break;
    case "June":
    case "July":
    case "August":
        System.out.println("Summer");
        break;
    case "September":
    case "October":
    case "November":
        System.out.println("Autumn");
        break;
    default:
        System.out.println("Invalid month");
}
```

### Switch Expression (Java 12+)

```java
String day = "Monday";

String typeOfDay = switch (day) {
    case "Monday", "Tuesday", "Wednesday", "Thursday", "Friday" -> "Weekday";
    case "Saturday", "Sunday" -> "Weekend";
    default -> "Invalid day";
};

System.out.println(typeOfDay);
```

## Loops

### For Loop

Used when you know how many times to iterate:

```java
// Basic for loop
for (int i = 0; i < 5; i++) {
    System.out.println("Iteration: " + i);
}
// Output: 0, 1, 2, 3, 4

// Countdown
for (int i = 10; i >= 1; i--) {
    System.out.println(i);
}

// Step by 2
for (int i = 0; i <= 10; i += 2) {
    System.out.println(i);  // 0, 2, 4, 6, 8, 10
}

// Multiple variables
for (int i = 0, j = 10; i < j; i++, j--) {
    System.out.println("i=" + i + ", j=" + j);
}
```

### Enhanced For Loop (For-Each)

Used to iterate over arrays or collections:

```java
int[] numbers = {10, 20, 30, 40, 50};

for (int num : numbers) {
    System.out.println(num);
}

// With Strings
String[] names = {"Alice", "Bob", "Charlie"};
for (String name : names) {
    System.out.println("Hello, " + name);
}
```

### While Loop

Executes as long as condition is true:

```java
int count = 0;

while (count < 5) {
    System.out.println("Count: " + count);
    count++;
}

// User input example
Scanner scanner = new Scanner(System.in);
String input = "";

while (!input.equals("quit")) {
    System.out.print("Enter command (or 'quit' to exit): ");
    input = scanner.nextLine();
    System.out.println("You entered: " + input);
}
scanner.close();
```

### Do-While Loop

Executes at least once, then checks condition:

```java
int number;
Scanner scanner = new Scanner(System.in);

do {
    System.out.print("Enter a positive number: ");
    number = scanner.nextInt();
} while (number <= 0);

System.out.println("You entered: " + number);
scanner.close();
```

**Difference between while and do-while:**

```java
// While: may not execute at all
int x = 10;
while (x < 5) {
    System.out.println("This won't print");
}

// Do-While: executes at least once
int y = 10;
do {
    System.out.println("This prints once");
} while (y < 5);
```

## Break and Continue

### Break

Exits the loop immediately:

```java
for (int i = 0; i < 10; i++) {
    if (i == 5) {
        break;  // Exit loop when i is 5
    }
    System.out.println(i);
}
// Output: 0, 1, 2, 3, 4

// Finding a number in array
int[] numbers = {10, 20, 30, 40, 50};
int target = 30;
boolean found = false;

for (int num : numbers) {
    if (num == target) {
        found = true;
        break;  // Stop searching once found
    }
}

System.out.println("Found: " + found);
```

### Continue

Skips the current iteration and continues with the next:

```java
for (int i = 0; i < 10; i++) {
    if (i % 2 == 0) {
        continue;  // Skip even numbers
    }
    System.out.println(i);
}
// Output: 1, 3, 5, 7, 9

// Skip negative numbers
int[] values = {-2, 5, -8, 10, -15, 20};
int sum = 0;

for (int val : values) {
    if (val < 0) {
        continue;  // Skip negative values
    }
    sum += val;
}

System.out.println("Sum of positive numbers: " + sum);  // 35
```

## Nested Loops

```java
// Multiplication table
for (int i = 1; i <= 5; i++) {
    for (int j = 1; j <= 5; j++) {
        System.out.print(i * j + "\t");
    }
    System.out.println();
}

// Pattern printing
for (int i = 1; i <= 5; i++) {
    for (int j = 1; j <= i; j++) {
        System.out.print("* ");
    }
    System.out.println();
}
// Output:
// *
// * *
// * * *
// * * * *
// * * * * *
```

## Practical Examples

### Example 1: Number Guessing Game

```java
import java.util.Random;
import java.util.Scanner;

public class GuessingGame {
    public static void main(String[] args) {
        Random random = new Random();
        Scanner scanner = new Scanner(System.in);
        
        int secretNumber = random.nextInt(100) + 1;  // 1-100
        int guess;
        int attempts = 0;
        
        System.out.println("Guess the number (1-100):");
        
        do {
            System.out.print("Enter your guess: ");
            guess = scanner.nextInt();
            attempts++;
            
            if (guess < secretNumber) {
                System.out.println("Too low!");
            } else if (guess > secretNumber) {
                System.out.println("Too high!");
            } else {
                System.out.println("Correct! You guessed in " + attempts + " attempts.");
            }
        } while (guess != secretNumber);
        
        scanner.close();
    }
}
```

### Example 2: Prime Number Checker

```java
import java.util.Scanner;

public class PrimeChecker {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter a number: ");
        int number = scanner.nextInt();
        
        if (number <= 1) {
            System.out.println(number + " is not prime");
        } else {
            boolean isPrime = true;
            
            for (int i = 2; i <= Math.sqrt(number); i++) {
                if (number % i == 0) {
                    isPrime = false;
                    break;
                }
            }
            
            if (isPrime) {
                System.out.println(number + " is prime");
            } else {
                System.out.println(number + " is not prime");
            }
        }
        
        scanner.close();
    }
}
```

### Example 3: Menu-Driven Calculator

```java
import java.util.Scanner;

public class MenuCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;
        
        while (running) {
            System.out.println("\n=== Calculator Menu ===");
            System.out.println("1. Addition");
            System.out.println("2. Subtraction");
            System.out.println("3. Multiplication");
            System.out.println("4. Division");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");
            
            int choice = scanner.nextInt();
            
            if (choice == 5) {
                running = false;
                System.out.println("Goodbye!");
                break;
            }
            
            if (choice < 1 || choice > 5) {
                System.out.println("Invalid option!");
                continue;
            }
            
            System.out.print("Enter first number: ");
            double num1 = scanner.nextDouble();
            System.out.print("Enter second number: ");
            double num2 = scanner.nextDouble();
            
            double result = 0;
            
            switch (choice) {
                case 1:
                    result = num1 + num2;
                    System.out.println("Result: " + result);
                    break;
                case 2:
                    result = num1 - num2;
                    System.out.println("Result: " + result);
                    break;
                case 3:
                    result = num1 * num2;
                    System.out.println("Result: " + result);
                    break;
                case 4:
                    if (num2 != 0) {
                        result = num1 / num2;
                        System.out.println("Result: " + result);
                    } else {
                        System.out.println("Error: Division by zero!");
                    }
                    break;
            }
        }
        
        scanner.close();
    }
}
```

## Practice Exercises

1. Write a program that prints all even numbers from 1 to 100
2. Create a program that calculates factorial of a number
3. Build a simple menu system with multiple options
4. Write a program that finds the largest number in an array
5. Create a multiplication table generator (user inputs the number)
6. Build FizzBuzz: Print numbers 1-100, but for multiples of 3 print "Fizz", for multiples of 5 print "Buzz", and for multiples of both print "FizzBuzz"
7. Create a palindrome checker for numbers

## Next Steps

Move on to **Module 4: Object-Oriented Programming** to learn about:
- Classes and objects
- Methods and constructors
- Encapsulation, inheritance, and polymorphism
- Interfaces and abstract classes

---

**Resources:**
- [Java Control Flow](https://docs.oracle.com/javase/tutorial/java/nutsandbolts/flow.html)
- [Java Loops](https://docs.oracle.com/javase/tutorial/java/nutsandbolts/for.html)
- [Switch Statements](https://docs.oracle.com/javase/tutorial/java/nutsandbolts/switch.html)
