
import java.util.Scanner;

public class ConsoleCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Calculator calc = new Calculator();
        boolean running = true;

        System.out.println("////////=== Java Calculator ===/////////");

        while (running) {
            System.out.println("\n1. Addition (+)");
            System.out.println("2. Subtraction (-)");
            System.out.println("3. Multiplication (*)");
            System.out.println("4. Division (/)");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            if (choice == 5) {
                System.out.println("Exiting...");
                break;
            }

            System.out.print("Enter first number: ");
            double num1 = sc.nextDouble();
            System.out.print("Enter second number: ");
            double num2 = sc.nextDouble();

            double result = 0;
            if (choice == 1) result = calc.add(num1, num2);
            else if (choice == 2) result = calc.subtract(num1, num2);
            else if (choice == 3) result = calc.multiply(num1, num2);
            else if (choice == 4) result = calc.divide(num1, num2);
            else {
                System.out.println("Invalid choice!");
                continue;
            }
            System.out.println("Result: " + result);
        }
        sc.close();
    }
}

