enum Operation {
    ADD('+'),
    SUBTRACT('-'),
    MULTIPLY('*'),
    DIVIDE('/');

    private final char symbol;

    Operation(char symbol) {
        this.symbol = symbol;
    }

    public char getSymbol() {
        return symbol;
    }

    public static Operation fromSymbol(char symbol) {
        for (Operation op : values()) {
            if (op.symbol == symbol) {
                return op;
            }
        }
        return null;
    }

    public double apply(double value1, double value2) {
        switch (this) {
            case ADD: return value1 + value2;
            case SUBTRACT: return value1 - value2;
            case MULTIPLY: return value1 * value2;
            case DIVIDE:
                if (value2 == 0) return 0;
                return value1 / value2;
            default: return 0;
        }
    }
}

public class Calculation {
    private double value1;
    private double value2;
    private Operation operation;
    private double result;

    public Calculation(double value1, double value2, Operation operation) {
        this.value1 = value1;
        this.value2 = value2;
        this.operation = operation;
        this.result = operation.apply(value1, value2);
    }

    @Override
    public String toString() {
        return String.format("%.2f %c %.2f = %.2f", value1, operation.getSymbol(), value2, result);
    }
}
