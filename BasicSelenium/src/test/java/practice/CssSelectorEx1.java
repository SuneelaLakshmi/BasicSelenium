package practice;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class CssSelectorEx1 {

	public static void main(String[] args) {
	  ChromeDriver driver = new ChromeDriver();
	 driver.get("http://www.Saucedemo.com/v1/");
	 driver.manage().window().maximize();
	 driver.findElement(By.cssSelector("#user-name")).sendKeys("standard_user");
	 driver.findElement(By.cssSelector("input#password")).sendKeys("secret_sauce");
	// driver.findElement(By.cssSelector(".btn_action")).click();
	 driver.findElement(By.cssSelector("input.btn_action")).click();
	  
	 // driver.get("https://www.amazon.in/");
	  //driver.manage().window().maximize();
	 
	  
	}

}
