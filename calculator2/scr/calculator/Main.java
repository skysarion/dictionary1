import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final NumberMemory memory = new NumberMemory();

    public static void main(String[] args) {

        boolean working = true;

        while (working) {
            showMenu();

            switch (getMenuChoice()) {
                case 1:
                    inputNumber();
                    break;

                case 2:
                    performCalculation();
                    break;

                case 3:
                    working = false;
                    break;
            }
        }

        scanner.close();
    }

    private static void showMenu() {
        System.out.println("\n1. Ввести число");
        System.out.println("2. Арифметика");
        System.out.println("3. Выход");
        System.out.print("Выбор: ");
    }

    private static int getMenuChoice() {
        while (true) {
            String value = scanner.nextLine().trim();

            if (InputCal.isValidMenuChoice(value)) {
                return Integer.parseInt(value);
            }

            System.out.print("Ошибка! Введите 1, 2 или 3: ");
        }
    }

    private static int getBase(String message) {
        while (true) {
            System.out.print(message);

            String value = scanner.nextLine().trim();

            if (InputCal.isValidBase(value)) {
                return Integer.parseInt(value);
            }

            System.out.println("Ошибка! Допустимо: 2, 8, 10, 16.");
        }
    }

    private static String getNumber(int base, String message) {
        while (true) {
            System.out.print(message);

            String value = scanner.nextLine().trim();

            if (InputCal.isValidNumber(value, base)) {
                return value;
            }

            System.out.println("Ошибка! Некорректное число.");
        }
    }

    private static String getOperation() {
        while (true) {
            System.out.print("Операция (+ - * / %): ");

            String operation = scanner.nextLine().trim();

            if (InputCal.isValidOperation(operation)) {
                return operation;
            }

            System.out.println("Ошибка! Допустимые операции: + - * / %");
        }
    }

    private static void inputNumber() {

        int base = getBase("Система (2/8/10/16): ");
        String number = getNumber(base, "Число: ");

        double decimalValue = NumberMemory.parse(number, base);

        memory.setValue(decimalValue);
        memory.display();
    }

    private static void performCalculation() {

        double firstNumber = memory.getDecimal();

        System.out.println("Текущее: " + firstNumber);
        memory.displayNumber(firstNumber, "Текущее число");

        int base = getBase("Система для второго числа (2/8/10/16): ");
        String number = getNumber(base, "Число: ");

        double secondNumber = NumberMemory.parse(number, base);

        memory.displayNumber(secondNumber, "Второе число");

        String operation = getOperation();

        ICal calculator = new Calculator();

        double result = calculator.calculate(
                firstNumber,
                secondNumber,
                operation
        );

        if (Double.isNaN(result)) {
            System.out.println("Ошибка! Деление на ноль.");
            return;
        }

        memory.setValue(result);

        System.out.println(
                "Результат (" + base + "-я система): "
                        + NumberMemory.toStringInBase(result, base)
        );

        memory.display();
    }
}