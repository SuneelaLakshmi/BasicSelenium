package AdvanceScenario;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingkeyboardStrokes {

	public static void main(String[] args) throws Throwable {
		//handling the keywordkeys
		//* using keys class---> static in nature
		//*using robot class---->non static
		
		 
		WebDriver driver=new ChromeDriver();
		driver.get("http://www.saucedemo.com");
		driver.manage().window().maximize();
		//driver.findElement(By.name("user-name")).sendKeys("standard_user");
		//driver.findElement(By.name("password")).sendKeys("secret_sauce");
		//WebElement password = driver.findElement(By.name("password"));
		//password.sendKeys("secret_sauce");
		//password.sendKeys(Keys.ENTER);
		//password.sendKeys("secret_sauce",Keys.ENTER);
		
		//0r
		//case-2
//		driver.findElement(By.name("user-name")).sendKeys("standard_user");
//		Thread.sleep(2000);
//		driver.findElement(By.name("password")).sendKeys("secret_sauce",Keys.ENTER);
		
		//case-3
//		WebElement username = driver.findElement(By.name("user-name"));
//		username.sendKeys("standard_user");
//		username.sendKeys(Keys.TAB,"secret_sauce",Keys.ENTER);
		
		//case-4
		
		//control keys
		WebElement username = driver.findElement(By.name("user-name"));
		username.sendKeys("standard_user");
		username.sendKeys(Keys.CONTROL,"secret_sauce",Keys.ENTER);
		Thread.sleep(2000);
		username.sendKeys(Keys.CONTROL+"c");
		username.sendKeys(Keys.TAB,Keys.CONTROL+"v");
		
	}

}
