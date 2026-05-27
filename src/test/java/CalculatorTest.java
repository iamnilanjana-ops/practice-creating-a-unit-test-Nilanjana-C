import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class CalculatorTest {

    @Test
    public void testAddReturnsCorrectSum() {
        int result = Calculator.add(5, 3);
        assertEquals(8, result);
    }

    @Test
    public void testAddWithZero() {
        int result = Calculator.add(0, 5);
        assertEquals(5, result);
    }
}