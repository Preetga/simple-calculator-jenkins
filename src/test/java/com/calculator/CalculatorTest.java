package com.calculator;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class CalculatorTest {

    Calculator c = new Calculator();

    @Test
    public void testAdd() {
        assertEquals(8, c.add(5, 3));
    }

    @Test
    public void testSubtract() {
        assertEquals(2, c.subtract(5, 3));
    }
}