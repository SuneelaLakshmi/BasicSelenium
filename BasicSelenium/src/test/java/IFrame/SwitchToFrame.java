package IFrame;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SwitchToFrame {

	public static void main(String[] args) throws Throwable {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(12));
	driver.get("https://demo.automationtesting.in/Frames.html");
	
	WebElement iframe = driver.findElement(By.xpath("//iframe[@id='singleframe']"));
	driver.switchTo().frame(iframe);
	
	Thread.sleep(0);
	WebElement input=driver.findElement(By.xpath("//input[@type='text']"));
	input.sendKeys("000000");
	Thread.sleep(2000);
	driver.quit();
	}

}
