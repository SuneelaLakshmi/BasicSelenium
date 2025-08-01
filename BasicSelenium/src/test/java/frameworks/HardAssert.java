package frameworks;

import org.testng.Assert;
import org.testng.annotations.Test;

public class HardAssert {
	@Test
	public void m1() {
		System.out.println("step1");
		System.out.println("step2");
		Assert.assertEquals("A","A","Assert is fail");
		System.out.println("Assert is pass");
		System.out.println("step3");
		System.out.println("step4");
	}
	@Test
	public void m2()
	{
		int ExData=10;
		int ActData=10;
		Assert.assertEquals(ActData, ExData);
	}

}
