package AdvanceScenario;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class web {

	public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.get("http://flipkart.com");
	driver.manage().window().maximize();
	List<WebElement> allLinks = driver.findElements(By.xpath("//a"));
    int count=0;
   for(WebElement link : allLinks)
   {
	   System.out.println(link.getAttribute("href"));
	   count++;
   }
   System.out.println("Total num of links-----"+count);
	}

}
