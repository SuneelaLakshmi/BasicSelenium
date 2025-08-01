package AdvanceScenario;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HnadlingBoardStrokesUsingRobotClass {

	public static void main(String[] args) throws Throwable  {
		WebDriver driver = new ChromeDriver();
//		driver.get("http://www.flipkart.com");
//		driver.manage().window().maximize();
//		driver.findElement(By.name("q")).sendKeys("pumma");
//		Robot rob = new Robot();
//		rob.keyPress(KeyEvent.VK_ENTER);
//		rob.keyRelease(KeyEvent.VK_ENTER);
		
		driver.get("http://www.saucedemo.com");
		driver.manage().window().maximize();
		driver.findElement(By.name("user-name")).sendKeys("Suneela");
		Robot rob = new Robot();
		 rob.keyPress(KeyEvent.VK_CONTROL);
		 rob.keyPress(KeyEvent.VK_A);
		 rob.keyRelease(KeyEvent.VK_CONTROL);
		 rob.keyRelease(KeyEvent.VK_A);
		 
		 
		 rob.keyPress(KeyEvent.VK_COPY);
		 rob.keyPress(KeyEvent.VK_PASTE);
		 
		 
		
		
		
	}

}
