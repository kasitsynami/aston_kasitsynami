import org.example.Factorial;
import static org.junit.jupiter.api.Assertions.*;

public class FactorialTest {

    @Test
    void testFactorial() {
        assertEquals(120, Factorial.calculate(5));
    }

    @Test
    void testZero() {
        assertEquals(1, Factorial.calculate(0));
    }

    @Test
    void testNegative() {
        assertThrows(IllegalArgumentException.class,
                () -> Factorial.calculate(-1));
    }