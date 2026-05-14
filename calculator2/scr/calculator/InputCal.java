public class InputCal {

    public static boolean isValidMenuChoice(String input) {
        if (input == null) {
            return false;
        }

        return input.matches("[1-3]");
    }

    public static boolean isValidBase(String input) {
        if (input == null) {
            return false;
        }

        return input.matches("2|8|10|16");
    }

    public static boolean isValidNumber(String input, int base) {

        if (input == null || input.isBlank()) {
            return false;
        }

        input = input.toUpperCase();

        String pattern;

        switch (base) {
            case 2:
                pattern = "[01]+(\\.[01]+)?";
                break;

            case 8:
                pattern = "[0-7]+(\\.[0-7]+)?";
                break;

            case 10:
                pattern = "\\d+(\\.\\d+)?|\\.\\d+";
                break;

            case 16:
                pattern = "[0-9A-F]+(\\.[0-9A-F]+)?";
                break;

            default:
                return false;
        }

        return input.matches(pattern);
    }

    public static boolean isValidOperation(String input) {
        if (input == null) {
            return false;
        }

        return input.matches("[+\\-*/%]");
    }
}