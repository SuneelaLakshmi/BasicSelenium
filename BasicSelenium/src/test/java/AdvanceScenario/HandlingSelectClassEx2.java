package AdvanceScenario;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class HandlingSelectClassEx2 {

	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.get("https://selenium08.blogspot.com/2019/11/dropdown.html ");
		driver.manage().window().maximize();
		
		WebElement monthnames = driver.findElement(By.name("Month"));
		Select select = new Select(monthnames);
		select.selectByIndex(2);
		Thread.sleep(2000);
		select.selectByValue("June");
		Thread.sleep(2000);
		select.selectByVisibleText("November");
		Thread.sleep(2000);
	}

}
