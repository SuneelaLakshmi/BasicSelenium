package AdvanceScenario;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ScrollByAmount {

	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://demowebshop.tricentis.com/ ");
		Actions act = new Actions(driver);
		act.scrollByAmount(0, 300).perform();
		Thread.sleep(2000);
		act.scrollByAmount(0, -300).perform();

	}

}
