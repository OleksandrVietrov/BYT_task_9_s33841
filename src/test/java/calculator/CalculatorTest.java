package calculator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    private static final double DELTA = 1e-9;

    private Calculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    // typical case
    @ParameterizedTest
    @CsvSource({
            "2, 3, 5",
            "-2, -3, -5",
            "0, 0, 0",
            "-1, 1, 0"
    })
    void addReturnsSum(double a, double b, double expected) {
        assertEquals(expected, calculator.add(a, b), DELTA);
    }

    // typical case with negatives
    @Test
    void subtractReturnsDifference() {
        assertEquals(2.0, calculator.subtract(5.0, 3.0), DELTA);
    }

    // a < b
    @Test
    void subtractWithNegativeResult() {
        assertEquals(-3.0, calculator.subtract(2.0, 5.0), DELTA);
    }

    // typical case
    @Test
    void multiplyReturnsProduct() {
        assertEquals(12.0, calculator.multiply(3.0, 4.0), DELTA);
    }

    // zero
    @Test
    void multiplyByZero() {
        assertEquals(0.0, calculator.multiply(7.0, 0.0), DELTA);
    }

    // typical case
    @Test
    void divideReturnsQuotient() {
        assertEquals(3.5, calculator.divide(7.0, 2.0), DELTA);
    }

    // division by zero is undefined
    @Test
    void divideByZeroThrowsIllegalArgument() {
        assertThrows(IllegalArgumentException.class,
                () -> calculator.divide(1.0, 0.0));
    }

    // zero numerator
    @Test
    void divideZeroByNumber() {
        assertEquals(0.0, calculator.divide(0.0, 5.0), DELTA);
    }

    // typical case
    @Test
    void powerReturnsProductOfBaseToExponent() {
        assertEquals(8.0, calculator.power(2.0, 3), DELTA);
    }

    // negative exponent
    @Test
    void powerWithNegativeExponent() {
        assertEquals(0.5, calculator.power(2.0, -1), DELTA);
    }

    // 0 to the power 0
    @Test
    void powerWithExponentZero() {
        assertEquals(1.0, calculator.power(0.0, 0), DELTA);
    }

    // 0 to a negative exponent is undefined
    @Test
    void powerZeroBaseNegativeExponentThrows() {
        assertThrows(IllegalArgumentException.class,
                () -> calculator.power(0.0, -1));
    }

    // typical case
    @Test
    void sqrtReturnsSquareRoot() {
        assertEquals(4.0, calculator.sqrt(16.0), DELTA);
    }

    // zero
    @Test
    void sqrtOfZero() {
        assertEquals(0.0, calculator.sqrt(0.0), DELTA);
    }

    // negative: not a real number
    @Test
    void sqrtOfNegativeThrowsIllegalArgument() {
        assertThrows(IllegalArgumentException.class,
                () -> calculator.sqrt(-4.0));
    }


    // typical case
    @Test
    void factorialReturnsFactorial() {
        assertEquals(120L, calculator.factorial(5));
    }

    // zero factorial
    @Test
    void factorialOfZeroIsOne() {
        assertEquals(1L, calculator.factorial(0));
    }

    // negative: undefined
    @Test
    void factorialOfNegativeThrowsIllegalArgument() {
        assertThrows(IllegalArgumentException.class,
                () -> calculator.factorial(-1));
    }

    // overflow: 21! does not fit in long
    @Test
    void factorialOverflowThrowsArithmeticException() {
        assertThrows(ArithmeticException.class,
                () -> calculator.factorial(21));
    }
}