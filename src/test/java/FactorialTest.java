import org.testng.Assert;
import org.testng.annotations.Test;

public class FactorialTest {

    @Test
    public void testFactorial() {
        Assert.assertEquals(Factorial.calc(5), 120);
    }
}
