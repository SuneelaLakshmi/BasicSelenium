package practice;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebDriverSwitchTo {

	public static void main(String[] args) {
		ChromeDriver driver = new ChromeDriver();
		driver.get("http://the-internet.herokuapp.com/javascript_alerts");
		driver.findElement(By.xpath("//button[text()='ClickforJS Alert']")).click();
		driver.switchTo().alert().accept();		
		

	}

}
