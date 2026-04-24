import org.testng.Assert;
import org.testng.annotations.Test;

public class CalculatorTest {

    @Test
    public void testAdd() {
        Assert.assertEquals(Calculator.add(2, 3), 5);
    }

    @Test
    public void testDiv() {
        Assert.assertEquals(Calculator.div(10, 2), 5);
    }
}
