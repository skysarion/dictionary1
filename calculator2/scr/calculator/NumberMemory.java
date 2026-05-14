public class NumberMemory {

    private double value;
    private int lastBase = 10;

    public void setValue(double value) {
        this.value = value;
    }

    public void setValue(double value, int base) {
        this.value = value;
        lastBase = base;
    }

    public double getDecimal() {
        return value;
    }

    public int getLastBase() {
        return lastBase;
    }

    public void setLastBase(int base) {
        lastBase = base;
    }

    public void display() {
        displayNumber(value, "Текущее");
    }

    public void displayNumber(double number, String title) {

        System.out.println(title + " 10-чная: " + number);

        if (!isInteger(number)) {
            System.out.println(title + " (дробное, другие СС не отображаются)");
            return;
        }

        int intValue = (int) number;

        System.out.println(title + " 2-чная: "
                + NumberConverter.toBinary(intValue));

        System.out.println(title + " 8-чная: "
                + NumberConverter.toOctal(intValue));

        System.out.println(title + " 16-чная: "
                + NumberConverter.toHex(intValue));

        if (lastBase != 10) {
            System.out.println(title + " "
                    + lastBase
                    + "-чная: "
                    + toStringInBase(number, lastBase));
        }
    }

    public void displayInBase(String title, int base) {

        if (!isInteger(value)) {
            System.out.println(title + " (дробное число)");
            return;
        }

        System.out.println(
                title + " "
                        + base
                        + "-чная: "
                        + toStringInBase(value, base)
        );
    }

    public static String toStringInBase(double number, int base) {

        if (!isInteger(number)) {
            return String.valueOf(number);
        }

        int intValue = (int) number;

        switch (base) {

            case 2:
                return NumberConverter.toBinary(intValue);

            case 8:
                return NumberConverter.toOctal(intValue);

            case 10:
                return String.valueOf(intValue);

            case 16:
                return NumberConverter.toHex(intValue);

            default:
                return Integer.toString(intValue, base);
        }
    }

    public static double parse(String value, int base) {

        if (base == 10) {
            return Double.parseDouble(value);
        }

        return NumberConverter.toDecimal(value, base);
    }

    private static boolean isInteger(double number) {
        return number == (int) number;
    }
}