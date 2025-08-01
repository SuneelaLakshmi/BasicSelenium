package practice;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class ChildToParent {

	public static void main(String[] args) {
		ChromeDriver driver = new ChromeDriver();
		driver.get("http://www.flipkart.com");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//input[@autocomplete='off']")).sendKeys("Iphone");
		driver.findElement(By.cssSelector("[type='Submit']")).click();
		String Price = driver.findElement(By.xpath("//div[text()='Apple iPhone 16 (Teal, 256 GB)']/../..//div[@class=\"col col-5-12 BfVC2z\"]")).getText();
		System.out.println("Price"+Price);
		
     
	}

}
