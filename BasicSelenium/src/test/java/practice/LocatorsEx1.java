package practice;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorsEx1 {

	public static void main(String[] args) {
		ChromeDriver driver = new ChromeDriver();
		//driver.get("https://www.saucedemo.com/v1/");
	    //driver.manage().window().maximize();
		//driver.findElement(By.id("user-name")).sendKeys("standard_user");
		//driver.findElement(By.id("password")).sendKeys("secret_sauce");
		//driver.findElement(By.id("login-button")).click();
		
		
		driver.get("https://www.instagram.com");
		driver.manage().window().maximize();
		driver.findElement(By.name("username")).sendKeys("8686012456");
		driver.findElement(By.name("password")).sendKeys("sunila2255");
		driver.findElement(By.className(" _acan _acap _acas _aj1- _ap30")).click();
		
		
		//driver.get("https://www.amazon.in/");
		//driver.manage().window().maximize();
		//driver.findElement(By.name("field-keywords")).sendKeys("puma");
		
		}

}
