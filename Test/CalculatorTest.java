package Test;

import static org.junit.Assert.assertEquals;
import org.junit.jupiter.api.Test;
import src.Calculator;

public class CalculatorTest {
    @Test
    void testAdd() {
        assertEquals(8, Calculator.add(4, 4));
    }
    @Test
    void testAddNegative() {
        assertEquals(0, Calculator.add(-4, 4));
    }
    @Test
    void testAddZero() {
        assertEquals(4, Calculator.add(4, 0));
    }
    @Test
    void testAddLargeNumbers() {
        assertEquals(1000000, Calculator.add(500000, 500000));
    }
    @Test
    void testAddNegativeNumbers() {
        assertEquals(-8, Calculator.add(-4, -4));
    }

}