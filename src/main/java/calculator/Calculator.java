package calculator;

public class Calculator {

    public double add(double a, double b) {
        return a + b;
    }

    public double subtract(double a, double b) {
        return a - b;
    }

    public double multiply(double a, double b) {
        return a * b;
    }

    public double divide(double a, double b) {
        if (b == 0.0) {
            throw new IllegalArgumentException("Division by zero");
        }
        return a / b;
    }

    public double power(double base, int exponent) {
        if (base == 0.0 && exponent < 0) {
            throw new IllegalArgumentException("0 raised to a negative exponent is undefined");
        }
        return Math.pow(base, exponent);
    }

    public double sqrt(double x) {
        if (x < 0.0) {
            throw new IllegalArgumentException("Square root of a negative number");
        }
        return Math.sqrt(x);
    }

    public long factorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Factorial of a negative number");
        }
        long result = 1L;
        for (int i = 2; i <= n; i++) {
            if (result > Long.MAX_VALUE / i) {
                throw new ArithmeticException("Factorial overflows long");
            }
            result *= i;
        }
        return result;
    }
}