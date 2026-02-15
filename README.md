# ☕ Java Programming Course - Fundamentos de Programación

[![Java](https://img.shields.io/badge/Java-SE%2017+-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://www.oracle.com/java/)
[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg?style=for-the-badge)](https://opensource.org/licenses/MIT)

A comprehensive Java programming course focusing on fundamental concepts, from basic syntax to object-oriented programming, file handling, and exception management.

## 📚 Course Overview

This course is designed to teach Java programming from the ground up, covering essential topics that every Java developer needs to master. Whether you're a complete beginner or looking to solidify your fundamentals, this course provides structured learning with practical examples.

### What You'll Learn

- ✅ Java basics: JDK, JRE, JVM, and development environment setup
- ✅ Core syntax: variables, data types, operators, and control flow
- ✅ Object-Oriented Programming: classes, inheritance, polymorphism, and interfaces
- ✅ Data structures: arrays, ArrayList, HashMap, and collections
- ✅ File I/O operations and exception handling
- ✅ Best practices and coding standards

## 🎯 Course Structure

### Module 1: Introduction to Java
- What is Java and why learn it?
- Understanding JDK, JRE, and JVM
- Installing and configuring Java Development Kit
- Your first Java program: Hello World
- Compiling and running Java applications

### Module 2: Basic Syntax and Data Types
- Variables and constants
- Primitive data types (int, float, double, boolean, char)
- String manipulation
- Type casting and conversion
- Operators: arithmetic, logical, comparison, and assignment
- Scanner class for user input

### Module 3: Control Flow
- Conditional statements (if-else, nested conditions)
- Switch statements
- Loops: for, while, do-while
- Break and continue statements
- Practical control flow patterns

### Module 4: Object-Oriented Programming (OOP)
- Classes and objects
- Methods and constructors
- Encapsulation: access modifiers (private, public, protected)
- Inheritance and the `extends` keyword
- Polymorphism: method overloading and overriding
- Abstract classes and interfaces
- The `static` and `final` keywords

### Module 5: Data Structures and Collections
- Arrays: single and multi-dimensional
- ArrayList for dynamic arrays
- HashMap for key-value pairs
- Iterating through collections
- Common collection operations and utilities

### Module 6: File Handling and Exceptions
- Reading files with `File` and `Scanner`
- Writing files with `FileWriter` and `PrintWriter`
- Understanding exceptions
- Try-catch-finally blocks
- Exception hierarchy
- Creating custom exceptions
- Best practices for error handling

## 🚀 Getting Started

### Prerequisites

- No prior programming experience required
- Basic computer literacy
- Willingness to learn and practice

### Installation

#### Windows
1. Download JDK from [Oracle](https://www.oracle.com/java/technologies/downloads/) or [OpenJDK](https://adoptium.net/)
2. Run the installer and follow the setup wizard
3. Set `JAVA_HOME` environment variable
4. Add Java to your PATH
5. Verify installation: `java -version`

#### macOS
```bash
# Using Homebrew
brew install openjdk@17

# Add to PATH (add to ~/.zshrc or ~/.bash_profile)
echo 'export PATH="/opt/homebrew/opt/openjdk@17/bin:$PATH"' >> ~/.zshrc

# Verify installation
java -version
```

#### Linux
```bash
# Ubuntu/Debian
sudo apt update
sudo apt install openjdk-17-jdk

# Fedora
sudo dnf install java-17-openjdk-devel

# Verify installation
java -version
```

### Development Environment

**Recommended IDEs:**
- [IntelliJ IDEA Community Edition](https://www.jetbrains.com/idea/download/) (Recommended)
- [Eclipse IDE](https://www.eclipse.org/downloads/)
- [Visual Studio Code](https://code.visualstudio.com/) with Java Extension Pack

**Command Line:**
- You can also use any text editor and compile/run from the command line
- Compile: `javac YourProgram.java`
- Run: `java YourProgram`

## 📂 Repository Structure

```
012-COURSE-Java/
├── modules/                    # Course modules with detailed lessons
│   ├── module-01-introduction/
│   ├── module-02-syntax-datatypes/
│   ├── module-03-control-flow/
│   ├── module-04-oop/
│   ├── module-05-collections/
│   └── module-06-files-exceptions/
├── projects/                   # Practical projects
│   ├── 01-rock-paper-scissors/
│   ├── 02-calculator/
│   └── 03-file-manager/
├── docs/                       # Additional documentation
│   └── setup/                  # Platform-specific setup guides
├── scripts/                    # Utility scripts
├── cheatsheets/               # Quick reference guides
├── assessments/               # Quizzes and exercises
└── README.md                  # This file
```

## 🎓 Practical Projects

The course includes hands-on projects to apply what you've learned:

1. **Rock, Paper, Scissors Game**
   - Single player mode (vs computer)
   - Two player mode
   - Statistics tracking

2. **Calculator Application**
   - Basic arithmetic operations
   - Error handling and validation
   - Multiple calculation methods

3. **File Manager**
   - File reading and writing
   - Data manipulation
   - Exception handling

## 📖 How to Use This Course

1. **Follow the Modules Sequentially**: Start with Module 1 and progress through each module in order
2. **Practice as You Go**: Type out the code examples yourself - don't just read them
3. **Complete the Projects**: Apply your knowledge by building the practical projects
4. **Review the Cheatsheets**: Use them as quick references while coding
5. **Take the Assessments**: Test your understanding with quizzes and exercises

## 🤝 Contributing

Contributions are welcome! Please read [CONTRIBUTING.md](CONTRIBUTING.md) for details on our code of conduct and the process for submitting pull requests.

## 📝 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## 👨‍💻 Author

**Leandro Narros**
- Portfolio: [leandronarros.com](#)
- GitHub: [@xKaitt995](https://github.com/xKaitt995)

## 🙏 Acknowledgments

- Based on university coursework from "Fundamentos de Programación"
- Inspired by industry best practices and modern Java development
- Community feedback and contributions

---

Happy Coding! ☕✨
