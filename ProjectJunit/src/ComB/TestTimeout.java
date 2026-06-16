package ComB;
 
import static org.junit.jupiter.api.Assertions.*;
 
import org.junit.jupiter.api.Test;
import java.time.Duration;
 
class TimeTest {
							//assertTimeOut(Limit,Code)
							//Duration.ofSeconds(2) -- time limit
	 @Test
	    void test1() {
	        assertTimeout(Duration.ofSeconds(2), () -> {
	            Thread.sleep(1000);
	            System.out.println("Executed Successfully");
	        });
	    }
	 @Test
	    void test2() {
	        assertTimeout(Duration.ofSeconds(2), () -> {
	            Thread.sleep(3000);
	            System.out.println("Executed");
	        });
	    }
	 @Test
	    void loginResponseTest() {
	        assertTimeout(Duration.ofSeconds(3), () -> {
	            Thread.sleep(2000);   
	            System.out.println("Login Successful");
	 });
	 }
	 @Test
	    void databaseConnectionTest() {
	        assertTimeout(Duration.ofSeconds(5), () -> {
	            Thread.sleep(3000);
	            System.out.println("Database Connected");
	        });
	    }
	  @Test
	    void apiResponseTest() {
	        assertTimeout(Duration.ofSeconds(4), () -> {
	            Thread.sleep(2000);
	            System.out.println("API Response Received");
	        });
	    }
	  @Test
	    void testAll() {
	        String name = "Vinod";
	        assertEquals("vinod", name);
	        assertNotEquals("nod", name);
	        assertTrue(name.length() > 3);
	        assertFalse(name.isEmpty());
	        assertNotNull(name);
	        assertTimeout(Duration.ofSeconds(2), () -> {
	            Thread.sleep(1000);
	            System.out.println("Executed within time");
	        });
	    }
}