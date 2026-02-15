# Module 1: Introduction to Java

## What is Java?

Java is a high-level, class-based, object-oriented programming language designed to have as few implementation dependencies as possible. It was originally developed by James Gosling at Sun Microsystems (now owned by Oracle Corporation) and released in 1995.

### Key Features

- **Platform Independent**: Write once, run anywhere (WORA)
- **Object-Oriented**: Everything is an object which makes it modular and flexible
- **Secure**: Built-in security features and no explicit pointer usage
- **Robust**: Strong memory management, exception handling, and type checking
- **Multi-threaded**: Built-in support for concurrent programming
- **High Performance**: Just-In-Time (JIT) compiler for optimized execution

### Why Learn Java?

1. **Industry Standard**: Used by millions of developers worldwide
2. **Versatile**: Web applications, mobile apps (Android), enterprise software, embedded systems
3. **Strong Job Market**: High demand for Java developers
4. **Rich Ecosystem**: Vast libraries, frameworks, and tools
5. **Great Learning Foundation**: Excellent for understanding programming fundamentals

## Understanding JDK, JRE, and JVM

### JVM (Java Virtual Machine)
- The runtime engine that executes Java bytecode
- Makes Java platform-independent
- Handles memory management and garbage collection

### JRE (Java Runtime Environment)
- JVM + Standard Java libraries
- Needed to run Java applications
- Does NOT include development tools

### JDK (Java Development Kit)
- JRE + Development tools (compiler, debugger, etc.)
- Everything you need to develop Java applications
- Required for programming in Java

```
┌─────────────────────────────────┐
│            JDK                  │
│  ┌───────────────────────────┐  │
│  │         JRE               │  │
│  │  ┌─────────────────────┐  │  │
│  │  │       JVM           │  │  │
│  │  │                     │  │  │
│  │  └─────────────────────┘  │  │
│  │  + Class Libraries        │  │
│  └───────────────────────────┘  │
│  + Development Tools (javac)    │
└─────────────────────────────────┘
```

## Installing Java Development Kit

### Windows

1. **Download JDK**
   - Go to [Oracle JDK](https://www.oracle.com/java/technologies/downloads/)
   - Or use [Adoptium OpenJDK](https://adoptium.net/) (recommended)
   - Download the Windows installer (.exe)

2. **Install JDK**
   - Run the installer
   - Follow the installation wizard
   - Note the installation directory (e.g., `C:\Program Files\Java\jdk-17`)

3. **Set Environment Variables**
   - Right-click "This PC" → Properties → Advanced system settings
   - Click "Environment Variables"
   - Under System Variables, click "New"
     - Variable name: `JAVA_HOME`
     - Variable value: `C:\Program Files\Java\jdk-17` (your JDK path)
   - Find "Path" in System Variables, click "Edit"
   - Add new entry: `%JAVA_HOME%\bin`

4. **Verify Installation**
   ```cmd
   java -version
   javac -version
   ```

### macOS

**Using Homebrew (Recommended):**
```bash
# Install Homebrew if not already installed
/bin/bash -c "$(curl -fsSL https://raw.githubusercontent.com/Homebrew/install/HEAD/install.sh)"

# Install OpenJDK
brew install openjdk@17

# Add to PATH
echo 'export PATH="/opt/homebrew/opt/openjdk@17/bin:$PATH"' >> ~/.zshrc
source ~/.zshrc

# Verify installation
java -version
javac -version
```

**Manual Installation:**
1. Download the macOS installer from Oracle or Adoptium
2. Run the `.dmg` file and follow instructions
3. Verify with `java -version`

### Linux

**Ubuntu/Debian:**
```bash
# Update package index
sudo apt update

# Install OpenJDK 17
sudo apt install openjdk-17-jdk

# Verify installation
java -version
javac -version
```

**Fedora:**
```bash
sudo dnf install java-17-openjdk-devel
java -version
```

**Arch Linux:**
```bash
sudo pacman -S jdk-openjdk
java -version
```

## Your First Java Program

### Hello World

Create a file named `HelloWorld.java`:

```java
public class HelloWorld {
    public static void main(String[] args) {
        System.out.println("Hello, World!");
    }
}
```

### Understanding the Code

- `public class HelloWorld`: Declares a public class named HelloWorld
- `public static void main(String[] args)`: The entry point of any Java application
- `System.out.println()`: Prints text to the console

### Compiling and Running

**Compile:**
```bash
javac HelloWorld.java
```
This creates `HelloWorld.class` (bytecode file)

**Run:**
```bash
java HelloWorld
```
Output: `Hello, World!`

## Development Environment Setup

### Recommended IDEs

1. **IntelliJ IDEA Community Edition** (Recommended)
   - Download: https://www.jetbrains.com/idea/download/
   - Free, powerful, beginner-friendly
   - Excellent code completion and debugging

2. **Eclipse IDE**
   - Download: https://www.eclipse.org/downloads/
   - Free, widely used
   - Good for enterprise development

3. **Visual Studio Code**
   - Download: https://code.visualstudio.com/
   - Install "Extension Pack for Java"
   - Lightweight and customizable

### Command Line Development

You can also use any text editor and compile/run from the terminal:

```bash
# Create a Java file
nano MyProgram.java

# Compile
javac MyProgram.java

# Run
java MyProgram
```

## Basic Java Program Structure

Every Java program follows this basic structure:

```java
// Package declaration (optional)
package com.example.myapp;

// Import statements
import java.util.Scanner;

// Class declaration
public class MyProgram {
    
    // Main method - program entry point
    public static void main(String[] args) {
        // Your code here
        System.out.println("My Java Program");
    }
    
    // Other methods and fields
}
```

### Key Rules

1. **Filename = Class name**: `MyProgram.java` must contain `class MyProgram`
2. **One public class per file**: Only one public class allowed per `.java` file
3. **Main method**: Must be `public static void main(String[] args)`
4. **Case sensitive**: Java is case-sensitive (`myVariable` ≠ `MyVariable`)
5. **Semicolons**: Every statement must end with `;`

## Practice Exercises

1. Create and run a "Hello, World!" program
2. Modify it to print your name
3. Create a program that prints multiple lines
4. Experiment with `System.out.print()` vs `System.out.println()`

## Next Steps

Once you're comfortable with the basics, move on to:
- Module 2: Basic Syntax and Data Types
- Learn about variables, data types, and operators
- Start building simple interactive programs

---

**Resources:**
- [Official Java Documentation](https://docs.oracle.com/en/java/)
- [Java Tutorials](https://docs.oracle.com/javase/tutorial/)
- [W3Schools Java](https://www.w3schools.com/java/)
