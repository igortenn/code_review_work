import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CalculatorTest {

    private final Calculator calc = new Calculator();

    @Test
    public void testAdd() {
        assertEquals(10, calc.add(5, 5));
        assertEquals(0, calc.add(-5, 5));
        assertEquals(-10, calc.add(-5, -5));
    }

    @Test
    public void testDif() {
        assertEquals(0, calc.dif(5, 5));
        assertEquals(10, calc.dif(15, 5));
        assertEquals(-10, calc.dif(-5, 5));
    }

    @Test
    public void testDiv() {
        assertEquals(2, calc.div(10, 5));
        assertEquals(3, calc.div(9, 3));
        // Проверка деления на ноль
        assertThrows(ArithmeticException.class, () -> calc.div(10, 0));
    }

    @Test
    public void testTimes() {
        assertEquals(50, calc.times(10, 5));
        assertEquals(0, calc.times(10, 0));
        assertEquals(-25, calc.times(-5, 5));
    }

    @Test
    public void testSolver() {
        // Твой solver: a=15, b=3
        // sum = 15+3=18
        // dived = 18/3=6
        // diff = 15-3=12
        // result = 6*12 = 72
        assertEquals(72, calc.solver());
    }
}
