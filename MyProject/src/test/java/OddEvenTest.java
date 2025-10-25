import static org.junit.Assert.assertEquals;
import org.junit.Test;
public class OddEvenTest {
    @Test
    public void testEvenNumber() {
        assertEquals("Even", OddEven.checkOddEven(4));
    }
    @Test
    public void testOddNumber() {
        assertEquals("Odd", OddEven.checkOddEven(5));
    }
    @Test
    public void testZero() {
        assertEquals("Even", OddEven.checkOddEven(0));
    }
    @Test
    public void testNegativeOdd() {
        assertEquals("Odd", OddEven.checkOddEven(-3));
    }

    @Test
    public void testNegativeEven() {
        assertEquals("Even", OddEven.checkOddEven(-8));
    }
}
