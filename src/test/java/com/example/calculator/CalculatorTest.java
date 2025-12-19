package com.example.calculator;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {
    private final Calculator calc = new Calculator();

    @Test
    void add() {
        assertEquals(5.0, calc.add(2, 3), 1e-9);
    }

    @Test
    void subtract() {
        assertEquals(-1.0, calc.subtract(2, 3), 1e-9);
    }

    @Test
    void multiply() {
        assertEquals(6.0, calc.multiply(2, 3), 1e-9);
    }

    @Test
    void divide() {
        assertEquals(2.0, calc.divide(6, 3), 1e-9);
    }

    @Test
    void divideByZero() {
        assertThrows(ArithmeticException.class, () -> calc.divide(1, 0));
    }
}
