package AdvanceScenario;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingAutoSuggestion {

	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.get("http://flipkart.com");
        driver.manage().window().maximize();
        driver.findElement(By.name("q")).sendKeys("nike");
        Thread.sleep(2000);
      List<WebElement> allsugg = driver.findElements(By.xpath("//ul[@class='_1sFryS _2x2Mmc _3ofZy1']//li"));
      for (WebElement sugg : allsugg) 
      {
    	  System.out.println(sugg.getText());
    	 if (sugg.getText().contains("nike running shoes"))
    	 {
    		 Thread.sleep(1000);
    		 sugg.click();
			
		}
	}
		
//		driver.get("http://amazon.in");
//		driver.manage().window().maximize();
//		driver.findElement(By.xpath("//input[@type='text']")).sendKeys("nike");
//		Thread.sleep(2000);
//		WebElement allsugg = driver.findElement(By.xpath("//div[@role='dialog']"));
//		for (String sugg: allsugg) {
     // --------------------------------------------------------------------------------
		
		
		
      
		}
		
		
	}


