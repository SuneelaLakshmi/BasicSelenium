package practice;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Scenario1 {

	public static void main(String[] args) {
		ChromeDriver driver = new ChromeDriver();
		driver.get("http://www.flipkart.com");
		driver.manage().window().maximize();
		driver.findElement(By.name("q")).sendKeys("iphone");
		driver.findElement(By.cssSelector("[type='submit']")).click();
		List<WebElement> phoneNames = driver.findElements(By.className("KzDlHZ"));
		List<WebElement>  phonePrices = driver.findElements(By.className("Nx9bqj _4b5DiR"));
		for (int i = 0; i < Math.min(phoneNames.size(),  phonePrices.size()); i++) {
            String name = phoneNames.get(i).getText();
            String price = phonePrices.get(i).getText();
            System.out.println(name + " --> " + price);
        }			
		}
       // for (WebElement phone : phoneNames) {
       //     System.out.println(phone.getText());
        //}
		 
		
		

	}


