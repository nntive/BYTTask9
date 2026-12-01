package calculator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Your tests for the Calculator class.
 * <p>
 * Write at least one test for every rule in the specification (the JavaDoc in Calculator.java).
 * Above every test, write a short comment explaining WHY you test this case.
 */
class CalculatorTest {

    private static final double DELTA = 1e-9;
    private Calculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    // Example "happy path" test: adding two positive numbers.
    @Test
    void addReturnsSumOfTwoPositiveNumbers() {
        assertEquals(5.0, calculator.add(2.0, 3.0), DELTA);
    }

    // Check adding negative numbers, zero and decimal values.
    @ParameterizedTest
    @CsvSource({
            "-2, -3, -5",
            "-2, 3, 1",
            "0, 8, 8",
            "0.1, 0.2, 0.3"
    })
    void addWorksWithDifferentNumbers(double a, double b, double expected) {
        assertEquals(expected, calculator.add(a, b), DELTA);
    }

    // Check subtraction order, negative results and zero.
    @ParameterizedTest
    @CsvSource({
            "5, 3, 2",
            "3, 5, -2",
            "-4, -2, -2",
            "0, 0, 0",
            "0.3, 0.1, 0.2"
    })
    void subtractReturnsCorrectDifference(double a, double b, double expected) {
        assertEquals(expected, calculator.subtract(a, b), DELTA);
    }

    // Check multiplication with negative numbers, zero and decimals.
    @ParameterizedTest
    @CsvSource({
            "3, 4, 12",
            "-2, 3, -6",
            "-2, -3, 6",
            "0, 7, 0",
            "1.5, 2, 3"
    })
    void multiplyReturnsCorrectProduct(double a, double b, double expected) {
        assertEquals(expected, calculator.multiply(a, b), DELTA);
    }

    // Check division with positive, negative and decimal results.
    @ParameterizedTest
    @CsvSource({
            "7, 2, 3.5",
            "-8, 2, -4",
            "8, -2, -4",
            "-8, -2, 4",
            "0, 8, 0",
            "1, 4, 0.25"
    })
    void divideReturnsCorrectQuotient(double a, double b, double expected) {
        assertEquals(expected, calculator.divide(a, b), DELTA);
    }

    // Division by zero is undefined.
    @Test
    void divideByZeroThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> calculator.divide(5, 0));
    }

    // Zero divided by zero is also undefined.
    @Test
    void zeroDividedByZeroThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> calculator.divide(0, 0));
    }

    // Check positive, negative and zero exponents.
    @ParameterizedTest
    @CsvSource({
            "2, 3, 8",
            "-2, 3, -8",
            "-2, 2, 4",
            "2, 0, 1",
            "2, -3, 0.125",
            "0, 3, 0",
            "1, 5, 1"
    })
    void powerReturnsCorrectResult(double base, int exponent, double expected) {
        assertEquals(expected, calculator.power(base, exponent), DELTA);
    }

    // Zero raised to a negative exponent is undefined.
    @Test
    void zeroToNegativePowerThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> calculator.power(0, -1));
    }

    // Check square roots of perfect squares and other non-negative values.
    @ParameterizedTest
    @CsvSource({
            "0, 0",
            "1, 1",
            "16, 4",
            "2.25, 1.5",
            "2, 1.4142135623730951"
    })
    void sqrtReturnsCorrectResult(double value, double expected) {
        assertEquals(expected, calculator.sqrt(value), DELTA);
    }

    // A negative number has no real square root.
    @Test
    void sqrtOfNegativeNumberThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> calculator.sqrt(-1));
    }

    // Check zero, one and the largest factorial that fits in long.
    @ParameterizedTest
    @CsvSource({
            "0, 1",
            "1, 1",
            "5, 120",
            "10, 3628800",
            "20, 2432902008176640000"
    })
    void factorialReturnsCorrectResult(int n, long expected) {
        assertEquals(expected, calculator.factorial(n));
    }

    // Factorial is not defined for negative integers.
    @Test
    void factorialOfNegativeNumberThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> calculator.factorial(-1));
    }

    // The result of 21 factorial does not fit in long.
    @Test
    void factorialOverflowThrowsException() {
        assertThrows(ArithmeticException.class, () -> calculator.factorial(21));
    }
}