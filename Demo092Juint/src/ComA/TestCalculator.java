package ComA;
import org.junit.Test;
import static org.junit.Assert.*;

public class TestCalculator {

    @Test
    public void testAdd() {
        Calculator1 c = new Calculator1();

        int result = c.add(2, 3);

        assertEquals(5, result); // ✅ test case
    }
}
