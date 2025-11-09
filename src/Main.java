import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("You can perform +, -, *, / operations.");

        while (true) {
            System.out.print("Enter first value (or type 0 to exit): ");
            double value1 = scanner.nextDouble();

            if (value1 == 0) {
                System.out.println("\n Exiting... Goodbye!");
                break;
            }

            System.out.print("Enter operation (+ - * /): ");
            char symbol = scanner.next().charAt(0);

            System.out.print("Enter second value: ");
            double value2 = scanner.nextDouble();

            Operation operation = Operation.fromSymbol(symbol);

            if (operation == null) {
                System.out.println("Invalid operation symbol! Try again.");
                continue;
            }

            Calculation calc = new Calculation(value1, value2, operation);
            System.out.println("Result " + calc);
        }

        scanner.close();
    }
}
