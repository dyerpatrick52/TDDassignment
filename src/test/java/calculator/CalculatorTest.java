package calculator;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CalculatorTest {

    private final Calculator calculator = new Calculator();

    @Test
    void addsTwoPositiveNumbers() {
        assertEquals(5, calculator.add(2, 3));
    }

    @Test
    void addsNegativeAndPositiveNumber() {
        assertEquals(1, calculator.add(-2, 3));
    }

    @Test
    void subtractsSmallerFromLarger() {
        assertEquals(2, calculator.subtract(5, 3));
    }

    @Test
    void subtractsLargerFromSmallerYieldsNegative() {
        assertEquals(-2, calculator.subtract(3, 5));
    }

    @Test
    void multipliesTwoPositiveNumbers() {
        assertEquals(20, calculator.multiply(4, 5));
    }

    @Test
    void multiplyingByZeroYieldsZero() {
        assertEquals(0, calculator.multiply(4, 0));
    }

    @Test
    void dividesEvenly() {
        assertEquals(5, calculator.divide(10, 2));
    }

    @Test
    void throwsClearErrorOnDivideByZero() {
        ArithmeticException exception = assertThrows(
                ArithmeticException.class,
                () -> calculator.divide(10, 0)
        );
        assertEquals("Cannot divide by zero", exception.getMessage());
    }
}
