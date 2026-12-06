import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    Calculator calculator = new Calculator();

    @Test
    void add() {
        assertEquals(15, calculator.add(7, 8), "Ошибка в методе add");
    }

    @Test
    void dif() {
        assertEquals(3, calculator.dif(11, 8), "Ошибка в методе dif");
    }

    @Test
    void div() {
        assertEquals(3, calculator.div(12, 4), "Ошибка в методе div");
    }

    @Test
    void times() {
        assertEquals(100, calculator.times(10, 10), "Ошибка в методе times");
    }

    @Test
    void solver() {
        assertEquals(40, calculator.solver(15, 5), "Ошибка в методе solver");

        assertEquals(32, calculator.solver(12, 4), "Ошибка в методе solver");
    }
}