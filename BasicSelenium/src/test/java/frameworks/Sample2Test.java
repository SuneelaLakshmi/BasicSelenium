package frameworks;

import org.testng.annotations.Test;


public class Sample2Test {
	@Test(invocationCount = 3)
	
	public void CreateProduct()
	{
		
		System.out.println("Prouduct Created");
		
	}
	@Test(dependsOnMethods = "CreateProduct",priority = 3)
	
	public void modifyProduct()
	{
		System.out.println("Product Modifed");
		
	}
	@Test(dependsOnMethods = "CreateProduct",priority = 1)

	public void deleteProduct()
	{
		System.out.println("Product Failed");
	}

}
