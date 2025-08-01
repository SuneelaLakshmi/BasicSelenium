package AdvanceScenario;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class HandlingMouseHover {

	public static void main(String[] args) {
	
		WebDriver driver = new ChromeDriver();
//		driver.get("http://www.saucedemo.com");
//		driver.manage().window().maximize();
//		WebElement username = driver.findElement(By.id("user-name"));
//		WebElement password = driver.findElement(By.id("password"));
//		WebElement Login = driver.findElement(By.id("login-button"));
//		
		//Actions action = new Actions(driver);
//		action.sendKeys(username, "standard_user").perform();
//		action.sendKeys(password,"secret_sauce").perform();
//		action.click(Login).perform();
		
		
	//	action.sendKeys(username, "standard_user").sendKeys(password, "secret_sauce").click(Login).build().perform();
	//	-----------------------------------------------------------------------
		
		
		//driver.get("http://www.flipkart.com");
//		WebElement ele = driver.findElement(By.xpath("//span[text()='Fashion']"));
//		Actions act = new Actions(driver);
//		act.moveToElement(ele).perform();
		//-------------------------------------------------------------------------------------
//		driver.get("https://jqueryui.com/resources/demos/droppable/default.html");
//		WebElement drag = driver.findElement(By.id("draggable"));
//		WebElement drop = driver.findElement(By.id("droppable"));
//		Actions act = new Actions(driver);
//		act.clickAndHold(drag).perform();
//		act.release(drop).perform();
		//or
		//act.clickAndHold(drag).release(drop).perform();
//		act.dragAndDrop(drag, drop).perform();
		//------------------------------------------------------------
//		driver.get("https://demo.guru99.com/test/simple_context_menu.html");
//		WebElement click = driver.findElement(By.xpath("//button[text()='Double-Click Me To See Alert']"));
//		Actions act = new Actions(driver);
//		act.doubleClick(click).perform();
		//---------------------------------------------------------------------
		driver.get("http://www.makemytrip.com");
		Actions act = new Actions(driver);
		act.moveByOffset(10,20).click().perform();
		
	}

}
