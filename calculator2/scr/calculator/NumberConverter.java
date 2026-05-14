public class NumberConverter {
    public static int toDecimal(String number, int base) {
        return Integer.parseInt(number, base);
    }

    public static String toBinary(int decimal) {
        return Integer.toBinaryString(decimal);
    }

    public static String toOctal(int decimal) {
        return Integer.toOctalString(decimal);
    }

    public static String toHex(int decimal) {
        return Integer.toHexString(decimal).toUpperCase();
    }
}