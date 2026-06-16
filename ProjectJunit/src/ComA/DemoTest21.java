package ComA;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class DemoTest21 {

    @Test
    void arrayTest() {
        int[] arr1 = {10, 20, 30};
        int[] arr2 = {10, 20, 30};
        assertArrayEquals(arr1, arr2);
    }

    @Test
    void exceptionTest() {
        assertThrows(ArithmeticException.class, () -> {
            int a = 10 / 0;
        });
        
    }
}