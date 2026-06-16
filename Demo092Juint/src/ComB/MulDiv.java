package ComB;

import static org.junit.Assert.*;

import org.junit.Test;

import ComA.CalMulDiv;

public class MulDiv {

	@Test
	public void multest() {
		CalMulDiv d=new CalMulDiv();
		  assertEquals(25, d.mul(5, 5));
	}
	@Test
	public void divtest() {
		CalMulDiv e=new CalMulDiv();
		  assertEquals(1, e.div(5, 5));
	}
	

}
