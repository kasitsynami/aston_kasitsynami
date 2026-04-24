import org.testng.Assert;
import org.testng.annotations.Test;

public class CompareTest {

    @Test
    public void testEqual() {
        Assert.assertTrue(Compare.isEqual(5, 5));
    }
}
