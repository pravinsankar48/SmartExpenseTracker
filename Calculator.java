import java.util.Scanner;

/**
 * Simple command-line calculator utility.
 * Supports: +, -, *, /, % operations.
 */
public class Calculator {
    private double result = 0;
    private Scanner scanner;

    public Calculator(Scanner scanner) {
        this.scanner = scanner;
    }

    public double start() {
        System.out.println("\n🧮 CALCULATOR");
        System.out.println("─".repeat(40));
        System.out.println("Commands: number, +, -, *, /, %, =, clear, exit");

        double current = 0;
        String pendingOp = null;
        result = 0;
        boolean firstInput = true;

        while (true) {
            System.out.print("  calc> ");
            String input = scanner.nextLine().trim().toLowerCase();

            if (input.equals("exit") || input.equals("back")) {
                System.out.println("  Exiting calculator. Result: " + result);
                return result;
            }

            if (input.equals("clear") || input.equals("ac")) {
                result = 0; current = 0; pendingOp = null; firstInput = true;
                System.out.println("  Cleared. Result = 0");
                continue;
            }

            if (input.equals("=")) {
                if (pendingOp != null) {
                    result = applyOp(result, pendingOp, current);
                    pendingOp = null;
                }
                System.out.printf("  = %.2f%n", result);
                return result;
            }

            if (input.equals("+") || input.equals("-") || input.equals("*") || input.equals("/") || input.equals("%")) {
                if (firstInput) { result = current; firstInput = false; }
                else if (pendingOp != null) result = applyOp(result, pendingOp, current);
                pendingOp = input;
                System.out.printf("  Running: %.2f %s ?%n", result, input);
                current = 0;
                continue;
            }

            try {
                current = Double.parseDouble(input);
                if (firstInput) { result = current; }
                System.out.printf("  Input: %.2f%n", current);
            } catch (NumberFormatException e) {
                System.out.println("  ❌ Unknown input. Enter a number or operator (+,-,*,/,%,=,clear,exit).");
            }
        }
    }

    private double applyOp(double a, String op, double b) {
        return switch (op) {
            case "+" -> a + b;
            case "-" -> a - b;
            case "*" -> a * b;
            case "/" -> b != 0 ? a / b : (System.out.println("  ❌ Division by zero!") == null ? 0 : 0);
            case "%" -> a % b;
            default  -> a;
        };
    }
}
