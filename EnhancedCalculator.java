import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.InputMismatchException;
import java.util.Scanner;

public class EnhancedCalculator {

    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        boolean running = true;

        while (running) {
            try {
                System.out.println("\n=== Enhanced Calculator ===");
                System.out.println("1. Add");
                System.out.println("2. Subtract");
                System.out.println("3. Multiply");
                System.out.println("4. Divide");
                System.out.println("5. Square Root");
                System.out.println("6. Power");
                System.out.println("7. Temperature Conversion (C ↔ F)");
                System.out.println("8. Currency Conversion (USD → EUR)");
                System.out.println("9. Exit");
                System.out.print("Choose option: ");

                int choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {
                    case 1 -> arithmeticOperation("add");
                    case 2 -> arithmeticOperation("subtract");
                    case 3 -> arithmeticOperation("multiply");
                    case 4 -> arithmeticOperation("divide");
                    case 5 -> squareRoot();
                    case 6 -> power();
                    case 7 -> temperatureConversion();
                    case 8 -> currencyConversion();
                    case 9 -> running = false;
                    default -> System.out.println("Invalid option!");
                }

            } catch (NumberFormatException e) {
                System.out.println("Invalid number input! Try again.");
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        System.out.println("Calculator closed.");
    }

    private static BigDecimal getNumber(String message) {
        System.out.print(message);
        return new BigDecimal(scanner.nextLine());
    }

    private static void arithmeticOperation(String operation) {

        BigDecimal num1 = getNumber("Enter first number: ");
        BigDecimal num2 = getNumber("Enter second number: ");

        switch (operation) {
            case "add" ->
                    System.out.println("Result: " + num1.add(num2));

            case "subtract" ->
                    System.out.println("Result: " + num1.subtract(num2));

            case "multiply" ->
                    System.out.println("Result: " + num1.multiply(num2));

            case "divide" -> {
                if (num2.compareTo(BigDecimal.ZERO) == 0) {
                    throw new ArithmeticException("Cannot divide by zero!");
                }
                System.out.println("Result: " +
                        num1.divide(num2, 10, RoundingMode.HALF_UP));
            }
        }
    }

    private static void squareRoot() {
        BigDecimal number = getNumber("Enter number: ");

        if (number.compareTo(BigDecimal.ZERO) < 0) {
            throw new ArithmeticException("Cannot calculate square root of negative number.");
        }

        double result = Math.sqrt(number.doubleValue());
        System.out.println("Result: " + result);
    }

    private static void power() {
        BigDecimal base = getNumber("Enter base: ");
        int exponent = Integer.parseInt(scanner.nextLine());

        BigDecimal result = base.pow(exponent);
        System.out.println("Result: " + result);
    }

    private static void temperatureConversion() {
        BigDecimal temp = getNumber("Enter temperature: ");

        System.out.println("1. Celsius to Fahrenheit");
        System.out.println("2. Fahrenheit to Celsius");

        int option = Integer.parseInt(scanner.nextLine());

        if (option == 1) {
            BigDecimal result = temp.multiply(new BigDecimal("9"))
                    .divide(new BigDecimal("5"))
                    .add(new BigDecimal("32"));
            System.out.println("Result: " + result + " °F");
        } else if (option == 2) {
            BigDecimal result = temp.subtract(new BigDecimal("32"))
                    .multiply(new BigDecimal("5"))
                    .divide(new BigDecimal("9"), 10, RoundingMode.HALF_UP);
            System.out.println("Result: " + result + " °C");
        }
    }

    private static void currencyConversion() {
        BigDecimal usd = getNumber("Enter amount in USD: ");

        
        BigDecimal exchangeRate = new BigDecimal("0.92");

        BigDecimal eur = usd.multiply(exchangeRate);
        System.out.println("EUR: " + eur);
    }
}
