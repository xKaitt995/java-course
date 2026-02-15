
/************************************************************
 * Simple Calculator with Exception Handling
 * Course: Java Fundamentals
 * Project 2: Multi-operation calculator with error handling
 ************************************************************/

import java.util.Scanner;

public class Calculator {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean valid = false;

        while (!valid) {
            try {
                System.out.println("\n===== Simple Calculator =====");
                System.out.print("Enter first number: ");
                double num1 = scanner.nextDouble();

                System.out.print("Enter operator (+, -, *, /, %): ");
                char operator = scanner.next().charAt(0);

                System.out.print("Enter second number: ");
                double num2 = scanner.nextDouble();

                double result = 0;

                switch (operator) {
                    case '+':
                        result = add(num1, num2);
                        valid = true;
                        break;
                    case '-':
                        result = subtract(num1, num2);
                        valid = true;
                        break;
                    case '*':
                        result = multiply(num1, num2);
                        valid = true;
                        break;
                    case '/':
                        if (num2 != 0) {
                            result = divide(num1, num2);
                            valid = true;
                        } else {
                            System.out.println("Error: Cannot divide by zero!");
                        }
                        break;
                    case '%':
                        if (num2 != 0) {
                            result = percentage(num1, num2);
                            valid = true;
                        } else {
                            System.out.println("Error: Cannot calculate percentage with zero!");
                        }
                        break;
                    default:
                        System.out.println("Invalid operator!");
                }

                if (valid) {
                    System.out.println("Result: " + result);
                }

            } catch (Exception e) {
                System.out.println("Invalid input! Please try again.");
                scanner.nextLine(); // Clear buffer
                continue;
            }
        }

        scanner.close();
    }

    public static double add(double a, double b) {
        return a + b;
    }

    public static double subtract(double a, double b) {
        return a - b;
    }

    public static double multiply(double a, double b) {
        return a * b;
    }

    public static double divide(double a, double b) {
        return a / b;
    }

    public static double percentage(double a, double b) {
        return (a / b) * 100;
    }
}
