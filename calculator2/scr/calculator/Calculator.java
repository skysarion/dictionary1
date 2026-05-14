public class Calculator implements ICal {

    @Override
    public double add(double a, double b) { return a + b; }
    @Override
    public double subtract(double a, double b) { return a - b; }
    @Override
    public double multiply(double a, double b) { return a * b; }
    @Override
    public double divide(double a, double b) { return b != 0 ? a / b : Double.NaN; }
    @Override
    public double modulo(double a, double b) { return b != 0 ? a % b : Double.NaN; }

    @Override
    public double calculate(double a, double b, String op) {
        switch (op) {
            case "+": return add(a, b);
            case "-": return subtract(a, b);
            case "*": return multiply(a, b);
            case "/": return divide(a, b);
            case "%": return modulo(a, b);
            default: return Double.NaN;
        }
    }
}