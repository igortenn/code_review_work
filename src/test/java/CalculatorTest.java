import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    @Test
    void add() {
        //TODO inser your realisation in test-method add
    }

    @Test
    void dif() {
        //TODO inser your realisation in test-method dif
    }

    @Test

    public void testDiv() {
        assertEquals(2, calc.div(10, 5));
        assertEquals(3, calc.div(9, 3));
        assertThrows(ArithmeticException.class, () -> calc.div(10, 0));

    }

    @Test
    void times() {
        //TODO inser your realisation in test-method times
    }

    @Test
    void solver() {
        //TODO inser your realisation in test-method solver
    }
}