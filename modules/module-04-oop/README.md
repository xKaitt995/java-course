# Module 4: Object-Oriented Programming (OOP)

Object-Oriented Programming is a programming paradigm based on the concept of "objects" that contain data (fields/attributes) and code (methods). Java is a pure OOP language where everything revolves around classes and objects.

## Four Pillars of OOP

1. **Encapsulation**: Bundling data and methods together, hiding internal state
2. **Inheritance**: Creating new classes from existing ones
3. **Polymorphism**: Objects of different types can be accessed through the same interface
4. **Abstraction**: Hiding complex implementation details

## Classes and Objects

### What is a Class?

A class is a blueprint or template for creating objects. It defines the properties (fields) and behaviors (methods) that objects of that class will have.

### What is an Object?

An object is an instance of a class. It represents a specific entity with its own state and behavior.

### Creating a Class

```java
public class Person {
    // Fields (attributes/properties)
    String name;
    int age;
    String email;
    
    // Method
    void introduce() {
        System.out.println("Hi, I'm " + name + " and I'm " + age + " years old.");
    }
}
```

### Creating Objects

```java
public class Main {
    public static void main(String[] args) {
        // Creating objects (instances)
        Person person1 = new Person();
        person1.name = "Leandro";
        person1.age = 25;
        person1.email = "leandro@example.com";
        
        Person person2 = new Person();
        person2.name = "Maria";
        person2.age = 30;
        person2.email = "maria@example.com";
        
        // Calling methods
        person1.introduce();  // Hi, I'm Leandro and I'm 25 years old.
        person2.introduce();  // Hi, I'm Maria and I'm 30 years old.
    }
}
```

## Constructors

Constructors are special methods used to initialize objects when they're created.

### Default Constructor

```java
public class Car {
    String brand;
    String model;
    int year;
    
    // Constructor
    public Car(String brand, String model, int year) {
        this.brand = brand;
        this.model = model;
        this.year = year;
    }
    
    void displayInfo() {
        System.out.println(year + " " + brand + " " + model);
    }
}

// Usage
Car car1 = new Car("Toyota", "Corolla", 2023);
car1.displayInfo();  // 2023 Toyota Corolla
```

### Constructor Overloading

```java
public class Student {
    String name;
    int age;
    String major;
    
    // Constructor 1
    public Student(String name, int age) {
        this.name = name;
        this.age = age;
        this.major = "Undecided";
    }
    
    // Constructor 2 (overloaded)
    public Student(String name, int age, String major) {
        this.name = name;
        this.age = age;
        this.major = major;
    }
    
    void display() {
        System.out.println(name + ", " + age + ", Major: " + major);
    }
}

// Usage
Student s1 = new Student("Ana", 20);
Student s2 = new Student("Carlos", 22, "Computer Science");
s1.display();  // Ana, 20, Major: Undecided
s2.display();  // Carlos, 22, Major: Computer Science
```

### `this` Keyword

`this` refers to the current object:

```java
public class Rectangle {
    int width;
    int height;
    
    public Rectangle(int width, int height) {
        this.width = width;    // this.width refers to the field
        this.height = height;  // width (parameter) and this.width (field)
    }
    
    int calculateArea() {
        return this.width * this.height;
    }
}
```

## Encapsulation

Encapsulation means hiding the internal state of an object and requiring all interaction to be performed through methods.

### Access Modifiers

- `public`: Accessible from anywhere
- `private`: Accessible only within the same class
- `protected`: Accessible within the same package and subclasses
- (default/package-private): Accessible only within the same package

### Getters and Setters

```java
public class BankAccount {
    private String accountNumber;
    private double balance;
    
    public BankAccount(String accountNumber, double initialBalance) {
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
    }
    
    // Getter
    public double getBalance() {
        return balance;
    }
    
    // Getter
    public String getAccountNumber() {
        return accountNumber;
    }
    
    // Method to deposit money
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: $" + amount);
        } else {
            System.out.println("Invalid amount!");
        }
    }
    
    // Method to withdraw money
    public boolean withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: $" + amount);
            return true;
        } else {
            System.out.println("Insufficient funds or invalid amount!");
            return false;
        }
    }
}

// Usage
BankAccount account = new BankAccount("123456", 1000.0);
account.deposit(500);        // Deposited: $500
account.withdraw(200);       // Withdrawn: $200
System.out.println("Balance: $" + account.getBalance());  // Balance: $1300.0
```

## Inheritance

Inheritance allows a class to inherit properties and methods from another class.

```java
// Parent class (superclass)
public class Animal {
    protected String name;
    protected int age;
    
    public Animal(String name, int age) {
        this.name = name;
        this.age = age;
    }
    
    public void eat() {
        System.out.println(name + " is eating");
    }
    
    public void sleep() {
        System.out.println(name + " is sleeping");
    }
}

// Child class (subclass)
public class Dog extends Animal {
    private String breed;
    
    public Dog(String name, int age, String breed) {
        super(name, age);  // Call parent constructor
        this.breed = breed;
    }
    
    public void bark() {
        System.out.println(name + " is barking: Woof! Woof!");
    }
    
    public void displayInfo() {
        System.out.println("Name: " + name + ", Age: " + age + ", Breed: " + breed);
    }
}

// Usage
Dog myDog = new Dog("Rex", 3, "German Shepherd");
myDog.eat();         // Inherited from Animal
myDog.sleep();       // Inherited from Animal
myDog.bark();        // Defined in Dog
myDog.displayInfo(); // Name: Rex, Age: 3, Breed: German Shepherd
```

### Method Overriding

```java
public class Cat extends Animal {
    public Cat(String name, int age) {
        super(name, age);
    }
    
    // Override parent method
    @Override
    public void eat() {
        System.out.println(name + " is eating fish");
    }
    
    public void meow() {
        System.out.println(name + " says: Meow!");
    }
}

// Usage
Cat myCat = new Cat("Whiskers", 2);
myCat.eat();  // Calls overridden method: Whiskers is eating fish
```

### `super` Keyword

`super` refers to the parent class:

```java
public class Employee {
    protected String name;
    protected double salary;
    
    public Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }
    
    public void work() {
        System.out.println(name + " is working");
    }
}

public class Manager extends Employee {
    private int teamSize;
    
    public Manager(String name, double salary, int teamSize) {
        super(name, salary);  // Call parent constructor
        this.teamSize = teamSize;
    }
    
    @Override
    public void work() {
        super.work();  // Call parent method
        System.out.println("Managing a team of " + teamSize + " people");
    }
}
```

## Polymorphism

Polymorphism allows objects of different types to be treated as objects of a common superclass.

### Method Overloading (Compile-time Polymorphism)

```java
public class Calculator {
    // Overloaded methods
    public int add(int a, int b) {
        return a + b;
    }
    
    public double add(double a, double b) {
        return a + b;
    }
    
    public int add(int a, int b, int c) {
        return a + b + c;
    }
}

// Usage
Calculator calc = new Calculator();
System.out.println(calc.add(5, 3));           // 8
System.out.println(calc.add(5.5, 3.2));       // 8.7
System.out.println(calc.add(1, 2, 3));        // 6
```

### Method Overriding (Runtime Polymorphism)

```java
public class Shape {
    public double calculateArea() {
        return 0;
    }
}

public class Circle extends Shape {
    private double radius;
    
    public Circle(double radius) {
        this.radius = radius;
    }
    
    @Override
    public double calculateArea() {
        return Math.PI * radius * radius;
    }
}

public class Rectangle extends Shape {
    private double width;
    private double height;
    
    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }
    
    @Override
    public double calculateArea() {
        return width * height;
    }
}

// Usage - Polymorphism in action
Shape shape1 = new Circle(5);
Shape shape2 = new Rectangle(4, 6);

System.out.println("Circle area: " + shape1.calculateArea());     // 78.54
System.out.println("Rectangle area: " + shape2.calculateArea());  // 24.0
```

## Abstract Classes

Abstract classes cannot be instantiated and may contain abstract methods (methods without implementation).

```java
public abstract class Vehicle {
    protected String brand;
    protected int year;
    
    public Vehicle(String brand, int year) {
        this.brand = brand;
        this.year = year;
    }
    
    // Abstract method (must be implemented by subclasses)
    public abstract void start();
    
    // Concrete method
    public void displayInfo() {
        System.out.println(year + " " + brand);
    }
}

public class Motorcycle extends Vehicle {
    public Motorcycle(String brand, int year) {
        super(brand, year);
    }
    
    @Override
    public void start() {
        System.out.println("Motorcycle started with kickstart");
    }
}

// Usage
Vehicle myBike = new Motorcycle("Honda", 2023);
myBike.start();        // Motorcycle started with kickstart
myBike.displayInfo();  // 2023 Honda
```

## Interfaces

Interfaces define a contract that classes must follow. They contain method signatures without implementation.

```java
public interface Playable {
    void play();
    void pause();
    void stop();
}

public class MusicPlayer implements Playable {
    private String currentSong;
    
    @Override
    public void play() {
        System.out.println("Playing: " + currentSong);
    }
    
    @Override
    public void pause() {
        System.out.println("Paused");
    }
    
    @Override
    public void stop() {
        System.out.println("Stopped");
        currentSong = null;
    }
    
    public void loadSong(String song) {
        this.currentSong = song;
    }
}
```

### Multiple Interfaces

A class can implement multiple interfaces:

```java
public interface Drawable {
    void draw();
}

public interface Resizable {
    void resize(int width, int height);
}

public class Image implements Drawable, Resizable {
    private int width;
    private int height;
    
    @Override
    public void draw() {
        System.out.println("Drawing image");
    }
    
    @Override
    public void resize(int width, int height) {
        this.width = width;
        this.height = height;
        System.out.println("Resized to " + width + "x" + height);
    }
}
```

## Static Keyword

### Static Fields

```java
public class Counter {
    static int count = 0;  // Shared by all instances
    
    public Counter() {
        count++;
    }
    
    public static int getCount() {
        return count;
    }
}

// Usage
Counter c1 = new Counter();
Counter c2 = new Counter();
Counter c3 = new Counter();
System.out.println(Counter.getCount());  // 3
```

### Static Methods

```java
public class MathUtils {
    public static int square(int number) {
        return number * number;
    }
    
    public static double average(int[] numbers) {
        int sum = 0;
        for (int num : numbers) {
            sum += num;
        }
        return (double) sum / numbers.length;
    }
}

// Usage (no object needed)
int result = MathUtils.square(5);  // 25
double avg = MathUtils.average(new int[]{10, 20, 30});  // 20.0
```

## Final Keyword

### Final Variables (Constants)

```java
public class Constants {
    public static final double PI = 3.14159;
    public static final int MAX_USERS = 100;
}
```

### Final Methods (Cannot be overridden)

```java
public class Parent {
    public final void importantMethod() {
        System.out.println("This cannot be overridden");
    }
}
```

### Final Classes (Cannot be inherited)

```java
public final class ImmutableClass {
    // Cannot be extended
}
```

## Practice Exercises

1. Create a `Book` class with title, author, ISBN, and price
2. Build a `Library` system with books and members
3. Create an inheritance hierarchy: `Person` → `Student` → `GraduateStudent`
4. Implement a simple banking system with Account, SavingsAccount, CheckingAccount
5. Create interfaces `Flyable` and `Swimmable`, then implement them in various animal classes
6. Build a shape calculator with Circle, Rectangle, Triangle using abstract classes

## Next Steps

Move on to **Module 5: Data Structures and Collections** to learn about:
- Arrays in depth
- ArrayList
- HashMap
- Collections framework

---

**Resources:**
- [Java OOP Concepts](https://docs.oracle.com/javase/tutorial/java/concepts/)
- [Java Inheritance](https://docs.oracle.com/javase/tutorial/java/IandI/subclasses.html)
- [Java Interfaces](https://docs.oracle.com/javase/tutorial/java/IandI/createinterface.html)
