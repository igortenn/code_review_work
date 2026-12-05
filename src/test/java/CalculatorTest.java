
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    Calculator calc = new Calculator();

    @Test
    void add() {
        assertEquals(8, calc.add(5, 3));
        assertEquals(10, calc.add(7, 3));
        assertEquals(0, calc.add(-5, 5));
    }

    @Test
    void dif() {
        assertEquals(6, calc.dif(10, 4));
        assertEquals(5, calc.dif(8, 3));
        assertEquals(-5, calc.dif(5, 10));
    }

    @Test
    public void testDiv() {
        assertEquals(2, calc.div(10, 5));
        assertEquals(3, calc.div(9, 3));
        assertThrows(ArithmeticException.class, () -> calc.div(10, 0));
    }

    @Test
    void times() {
        assertEquals(20, calc.times(4, 5));
        assertEquals(0, calc.times(5, 0));
        assertEquals(-15, calc.times(3, -5));
    }

    @Test
    void solver() {
        assertEquals(72, calc.solver());
    }
}
