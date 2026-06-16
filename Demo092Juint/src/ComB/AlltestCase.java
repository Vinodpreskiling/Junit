package ComB;

import static org.junit.Assert.*;

import org.junit.Test;
import org.junit.platform.suite.api.Select;
import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;

import ComA.CalculatorTest;
@Suite
@SelectClasses({CalculatorTest.class ,MulDiv.class})
public class AlltestCase {

	
	public void test() {
		
	}

}
