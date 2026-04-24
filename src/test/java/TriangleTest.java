import org.testng.Assert;
import org.testng.annotations.Test;

public class TriangleTest {

    @Test
    public void testArea() {
        Assert.assertEquals(Triangle.area(10, 2), 10.0);
    }
}
