import org.example.NumberComparator;
import static org.junit.jupiter.api.Assertions.*;

public class NumberComparatorTest {

    @Test
    void testEqual() {
        assertEquals(0, NumberComparator.compare(5, 5));
    }

    @Test
    void testLess() {
        assertTrue(NumberComparator.compare(3, 5) < 0);
    }

    @Test
    void testGreater() {
        assertTrue(NumberComparator.compare(7, 5) > 0);
    }