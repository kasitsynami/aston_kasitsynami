import org.example.Triangle;
import static org.junit.jupiter.api.Assertions.*;

public class TriangleTest {

    @Test
    void testArea() {
        assertEquals(6.0, Triangle.area(3, 4, 5));
    }

    @Test
    void testInvalid() {
        assertThrows(IllegalArgumentException.class,
                () -> Triangle.area(1, 2, 10));
    }