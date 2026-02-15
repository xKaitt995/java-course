# Module 2: Basic Syntax and Data Types

## Variables in Java

Variables are containers for storing data values. In Java, you must declare a variable's type before using it.

### Variable Declaration

```java
// Declaration
dataType variableName;

// Declaration and initialization
dataType variableName = value;

// Examples
int age;
age = 25;

// Or in one line
int score = 100;
String name = "Leandro";
```

### Naming Rules

- Must start with a letter, `$`, or `_`
- Cannot start with a number
- Case-sensitive (`age` ≠ `Age`)
- Cannot use Java keywords (`int`, `class`, `public`, etc.)
- Use camelCase by convention (`myVariableName`)

```java
// Valid
int age;
String firstName;
double _temp;
int $value;

// Invalid
int 2numbers;  // Starts with number
int my-var;    // Contains hyphen
int class;     // Reserved keyword
```

## Primitive Data Types

Java has 8 primitive data types:

### Integer Types

```java
byte myByte = 127;          // 8-bit: -128 to 127
short myShort = 32000;      // 16-bit: -32,768 to 32,767
int myInt = 2147483647;     // 32-bit: -2³¹ to 2³¹-1
long myLong = 9223372036854775807L;  // 64-bit: -2⁶³ to 2⁶³-1
```

### Floating-Point Types

```java
float myFloat = 3.14f;      // 32-bit decimal (less precise)
double myDouble = 3.14159;  // 64-bit decimal (more precise)
```

### Character Type

```java
char myChar = 'A';          // 16-bit Unicode character
char symbol = '@';
char unicode = '\u0041';    // Unicode 'A'
```

### Boolean Type

```java
boolean isJavaFun = true;
boolean isFishTasty = false;
```

### Data Type Summary

| Type | Size | Range | Example |
|------|------|-------|---------|
| byte | 1 byte | -128 to 127 | `byte b = 100;` |
| short | 2 bytes | -32,768 to 32,767 | `short s = 5000;` |
| int | 4 bytes | -2,147,483,648 to 2,147,483,647 | `int i = 100000;` |
| long | 8 bytes | -9,223,372,036,854,775,808 to 9,223,372,036,854,775,807 | `long l = 15000000000L;` |
| float | 4 bytes | ~6-7 decimal digits | `float f = 5.75f;` |
| double | 8 bytes | ~15 decimal digits | `double d = 19.99;` |
| boolean | 1 bit | true or false | `boolean b = true;` |
| char | 2 bytes | 0 to 65,535 (Unicode) | `char c = 'A';` |

## String (Reference Type)

String is NOT a primitive type - it's a class (reference type):

```java
String greeting = "Hello, World!";
String name = "Leandro";
String empty = "";

// String methods
int length = greeting.length();           // 13
String upper = greeting.toUpperCase();    // "HELLO, WORLD!"
String lower = greeting.toLowerCase();    // "hello, world!"
boolean contains = greeting.contains("World");  // true
String sub = greeting.substring(0, 5);    // "Hello"

// String concatenation
String fullName = "Leandro" + " " + "Narros";
String age = "Age: " + 25;  // "Age: 25"
```

## Constants (Final Variables)

Use `final` keyword to create constants:

```java
final double PI = 3.14159;
final int MAX_SCORE = 100;
final String APP_NAME = "Calculator";

// PI = 3.14;  // ERROR: Cannot reassign final variable
```

## Type Casting

### Implicit Casting (Widening)
Automatic conversion from smaller to larger type:

```java
int myInt = 9;
double myDouble = myInt;  // Automatic casting: int to double
System.out.println(myDouble);  // 9.0
```

### Explicit Casting (Narrowing)
Manual conversion from larger to smaller type:

```java
double myDouble = 9.78;
int myInt = (int) myDouble;  // Manual casting: double to int
System.out.println(myInt);  // 9 (decimal part lost)
```

### Type Casting Hierarchy

```
byte → short → int → long → float → double
       char →
```

```java
// Examples
byte b = 10;
int i = b;      // Implicit (widening)

int x = 100;
byte y = (byte) x;  // Explicit (narrowing)

// String to primitive
int num = Integer.parseInt("123");
double d = Double.parseDouble("3.14");
boolean bool = Boolean.parseBoolean("true");

// Primitive to String
String str1 = String.valueOf(123);
String str2 = Integer.toString(456);
```

## Operators

### Arithmetic Operators

```java
int a = 10;
int b = 3;

int sum = a + b;        // 13 (Addition)
int diff = a - b;       // 7  (Subtraction)
int product = a * b;    // 30 (Multiplication)
int quotient = a / b;   // 3  (Division)
int remainder = a % b;  // 1  (Modulus)

a++;  // Increment: a = a + 1
b--;  // Decrement: b = b - 1
```

### Assignment Operators

```java
int x = 10;
x += 5;   // x = x + 5  → 15
x -= 3;   // x = x - 3  → 12
x *= 2;   // x = x * 2  → 24
x /= 4;   // x = x / 4  → 6
x %= 5;   // x = x % 5  → 1
```

### Comparison Operators

```java
int a = 10;
int b = 5;

boolean result1 = (a == b);  // false (Equal to)
boolean result2 = (a != b);  // true  (Not equal)
boolean result3 = (a > b);   // true  (Greater than)
boolean result4 = (a < b);   // false (Less than)
boolean result5 = (a >= 10); // true  (Greater or equal)
boolean result6 = (b <= 5);  // true  (Less or equal)
```

### Logical Operators

```java
boolean x = true;
boolean y = false;

boolean and = x && y;   // false (AND - both must be true)
boolean or = x || y;    // true  (OR - at least one true)
boolean not = !x;       // false (NOT - inverts value)

// Short-circuit evaluation
boolean result = (5 > 3) && (10 < 20);  // true
```

## Scanner for User Input

The `Scanner` class allows reading user input:

```java
import java.util.Scanner;

public class UserInput {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Reading different types
        System.out.print("Enter your name: ");
        String name = scanner.nextLine();
        
        System.out.print("Enter your age: ");
        int age = scanner.nextInt();
        
        System.out.print("Enter your height (m): ");
        double height = scanner.nextDouble();
        
        System.out.print("Are you a student? (true/false): ");
        boolean isStudent = scanner.nextBoolean();
        
        // Output
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Height: " + height + "m");
        System.out.println("Student: " + isStudent);
        
        scanner.close();  // Always close the scanner
    }
}
```

### Scanner Methods

| Method | Description | Example |
|--------|-------------|---------|
| `nextLine()` | Reads a line of text | `String s = scanner.nextLine();` |
| `next()` | Reads a word | `String word = scanner.next();` |
| `nextInt()` | Reads an integer | `int num = scanner.nextInt();` |
| `nextDouble()` | Reads a double | `double d = scanner.nextDouble();` |
| `nextBoolean()` | Reads a boolean | `boolean b = scanner.nextBoolean();` |
| `nextFloat()` | Reads a float | `float f = scanner.nextFloat();` |

## Complete Example: Simple Calculator

```java
import java.util.Scanner;

public class SimpleCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== Simple Calculator ===");
        
        System.out.print("Enter first number: ");
        double num1 = scanner.nextDouble();
        
        System.out.print("Enter operator (+, -, *, /): ");
        char operator = scanner.next().charAt(0);
        
        System.out.print("Enter second number: ");
        double num2 = scanner.nextDouble();
        
        double result = 0;
        
        if (operator == '+') {
            result = num1 + num2;
        } else if (operator == '-') {
            result = num1 - num2;
        } else if (operator == '*') {
            result = num1 * num2;
        } else if (operator == '/') {
            if (num2 != 0) {
                result = num1 / num2;
            } else {
                System.out.println("Error: Division by zero!");
                scanner.close();
                return;
            }
        } else {
            System.out.println("Invalid operator!");
            scanner.close();
            return;
        }
        
        System.out.println("Result: " + num1 + " " + operator + " " + num2 + " = " + result);
        
        scanner.close();
    }
}
```

## Practice Exercises

1. Create variables of each primitive type and print them
2. Write a program that converts Celsius to Fahrenheit
3. Create a program that calculates the area of a circle (use `final double PI`)
4. Build a simple calculator using Scanner
5. Write a program that swaps two numbers
6. Create a VAT calculator (takes price, adds 21% tax)

## Common Mistakes to Avoid

```java
// Mistake 1: Integer division
int result = 5 / 2;  // result is 2, not 2.5!
double correct = 5.0 / 2;  // 2.5

// Mistake 2: Forgetting 'L' for long
long big = 9999999999;  // ERROR: number too large
long correct = 9999999999L;  // Correct

// Mistake 3: Forgetting 'f' for float
float num = 3.14;  // ERROR: requires 'f' suffix
float correct = 3.14f;  // Correct

// Mistake 4: Not closing Scanner
Scanner sc = new Scanner(System.in);
// ... use scanner ...
sc.close();  // Always close!
```

## Next Steps

Move on to **Module 3: Control Flow** to learn about:
- If-else statements
- Switch statements
- Loops (for, while, do-while)
- Break and continue

---

**Resources:**
- [Java Data Types](https://docs.oracle.com/javase/tutorial/java/nutsandbolts/datatypes.html)
- [Java Operators](https://docs.oracle.com/javase/tutorial/java/nutsandbolts/operators.html)
- [Scanner Class](https://docs.oracle.com/javase/8/docs/api/java/util/Scanner.html)
