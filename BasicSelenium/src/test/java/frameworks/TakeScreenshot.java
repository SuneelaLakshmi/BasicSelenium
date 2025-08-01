package frameworks;



import java.io.File;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;



public class TakeScreenshot {
	@Test
	public void m1()
	{
		WebDriver driver = new ChromeDriver();
		driver.get("http://www.flipkart.com");
		driver.manage().window().maximize();
		TakeScreenshot ts = (TakeScreenshot)driver;
		
	}

}
