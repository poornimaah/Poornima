
package frameWork;

import org.testng.Assert;
import org.testng.annotations.Test;

public class HardAssert {

	@Test
	public void hardAssert()
	{
		
		System.out.println("Step1");
		System.out.println("step2");
		Assert.assertEquals("true", "true");
		System.out.println("step3");
		System.out.println("step4");
	}
	
	public void m2()
	{
	 String actData = "qspiders";
	 String expData = "qspiders";
	 Assert.assertEquals(actData, expData);
	}
}