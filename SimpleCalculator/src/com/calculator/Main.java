package com.calculator;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=========================================");
        System.out.println("       Smart Expression Calculator       ");
        System.out.println("=========================================");
        System.out.println("Type any math expression (e.g., (10 + 20) * 5 / 2)");
        System.out.println("Type 'exit' to quit the program.\n");

        while (true) {
            System.out.print("Enter Expression: ");
            String input = scanner.nextLine();

            // Quit program if user types 'exit'
            if (input.equalsIgnoreCase("exit")) {
                System.out.println("Thank you for using the calculator! Goodbye.");
                break;
            }

            // Skip empty input
            if (input.trim().isEmpty()) {
                continue;
            }

            // Evaluate expression and print result
            String result = Calculator.evaluate(input);
            System.out.println("Result: " + result + "\n");
        }

        scanner.close();
    }
}