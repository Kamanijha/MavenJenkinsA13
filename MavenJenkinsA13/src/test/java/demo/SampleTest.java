package demo;

import org.testng.annotations.Test;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class SampleTest {

	@Test
	public void case1() {
		Reporter.log("this  is case1 " , true);
	}
	
	public void case2() {
		Reporter.log("this  is case2 " , true);
	}
	
}
