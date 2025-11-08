import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter first number (a): ");
        double a = scanner.nextDouble();
        
        System.out.print("Enter second number (b): ");
        double b = scanner.nextDouble();
        
        System.out.print("Enter operator (+, -, *, /): ");
        char operator = scanner.next().charAt(0);
        double result = calculate(a, b, operator);

        if (Double.isNaN(result)) {
            System.out.println("Error: Invalid Operator");
        } else {
            System.out.println("Result: " + result);
        }

        scanner.close();
    }

    public static double calculate(double a, double b, char operator) {
        double result;
        switch (operator) {
            case '+': 
                result = a + b;
                break;
            case '-': 
                result = a - b;
                break;
            case '*': 
                result = a * b;
                break;
            case '/': 
                if (b == 0) {
                    System.out.println("Error: Division by zero");
                    result = Double.NaN;
                } else {
                    result = a / b;
                }
                break;
            default: 
                result = Double.NaN; 
                break;
        }
        return result;
    }
}
