package practice;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorEx2 {

	public static void main(String[] args) {
	     ChromeDriver driver = new ChromeDriver();
	   // driver.get("http://flipkart.com");
	     //driver.manage().window().maximize();
	     //driver.findElement(By.name("q")).sendKeys("Bluetooth");
	     
	     //driver.findElement(By.linkText("Mobiles")).click();
	      driver.get("http://amazon.in");
	     driver.findElement(By.linkText("MX Player")).click();

	}

}
