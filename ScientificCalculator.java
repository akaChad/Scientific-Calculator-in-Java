import java.util.Scanner;


public class ScientificCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String equation;

        System.out.println("Scientific Calculator");
        System.out.println("Enter an equation such as 2 + 3 * 4, or use sqrt 81.");
        System.out.println("Type quit when you are finished.");

        do {
            System.out.print("\nEquation: ");
            equation = input.nextLine().trim();

            if (equation.equalsIgnoreCase("quit")) {
                continue;
            }
            //Splitting the equations numbers into separate parts
            String[] parts = equation.split("\\s+");
            // One-number functions: sqrt 81, sin 30, cos 60, or tan 45.
            if (parts.length == 2 && (parts[0].equalsIgnoreCase("sqrt")
                    || parts[0].equalsIgnoreCase("sin")
                    || parts[0].equalsIgnoreCase("cos")
                    || parts[0].equalsIgnoreCase("tan"))) {
                try {
                    double number = Double.parseDouble(parts[1]);
                    String function = parts[0].toLowerCase();

                    switch (function) {
                        case "sqrt":
                            if (number < 0) {
                                System.out.println("Cannot calculate the square root of a negative number.");
                            } else {
                                System.out.println("Result: " + Math.sqrt(number));
                            }
                            break;
                        case "sin":
                            System.out.println("Result: " + Math.sin(Math.toRadians(number)));
                            break;
                        case "cos":
                            System.out.println("Result: " + Math.cos(Math.toRadians(number)));
                            break;
                        case "tan":
                            System.out.println("Result: " + Math.tan(Math.toRadians(number)));
                            break;
                    }

                } catch (NumberFormatException exception) {
                    System.out.println("The value after the function must be a valid number.");
                }
                // Skip the two-number equation code and begin the next session.
                continue;
            }
            if (parts.length < 3 || parts.length % 2 == 0) {
                System.out.println("Use this format: number operator number [operator number ...]");
                continue;
            }

            try {
                double result = Double.parseDouble(parts[0]);
                boolean validEquation = true;

                // Each pass uses the current operator and the number after it.
                for (int index = 1; index < parts.length; index += 2) {
                    String operator = parts[index];
                    double nextNumber = Double.parseDouble(parts[index + 1]);

                    switch (operator) {
                        case "+":
                            result += nextNumber;
                            break;
                        case "-":
                            result -= nextNumber;
                            break;
                        case "*":
                            result *= nextNumber;
                            break;
                        case "/":
                            if (nextNumber == 0) {
                                System.out.println("You cannot divide by zero.");
                                validEquation = false;
                                break;
                            }
                            result /= nextNumber;
                            break;
                        case "^":
                            result = Math.pow(result, nextNumber);
                            break;
                        default:
                            System.out.println("Unsupported operator. Use +, -, *, /, ^, or sqrt number.");
                            validEquation = false;
                            break;
                    }

                    if (!validEquation) {
                        break;
                    }
                }

                if (validEquation) {
                    System.out.println("Result: " + result);
                }
            } catch (NumberFormatException exception) {
                System.out.println("Both values must be valid numbers.");
            }
        } while (!equation.equalsIgnoreCase("quit"));

        input.close();
        System.out.println("Goodbye!");
    }
}
