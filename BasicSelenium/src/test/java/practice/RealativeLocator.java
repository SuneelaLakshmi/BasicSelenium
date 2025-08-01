package practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;

public class RealativeLocator {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("http://demowebshop.tricentis.com");
	//	driver.findElement(By.linkText("Log in")).click();
	//	driver.findElement(By.xpath("//input[@value='Log in']")).click();
	    //relative locator
		//above()
		//below()
		//toLeftOf()
		//toRightOf()
		//near()
		
		//near():-driver.findElement(Relativelocator.with(By.tagName("").near(ref);
		
		//WebElement SearchIcon = driver.findElement(By.xpath("//input[@class='search-box-text ui-autocomplete-input']"));
		//driver.findElement(RelativeLocator.with(By.tagName("input")).near(SearchIcon)).sendKeys("Books");
	 
		//  WebElement refEle = driver.findElement(By.cssSelector("[value='Search store']"));
	   // driver.findElement(RelativeLocator.with(By.xpath("input")).toRightOf(refEle)).click();
		
		//WebElement left = driver.findElement(By.xpath("//input[@type=\"submit\"]"));
		//driver.findElement(RelativeLocator.with(By.xpath("input")).toLeftOf(left)).click();
		
		driver.findElement(By.linkText("Log in")).click();
		WebElement Pass = driver.findElement(By.id("Password"));
		driver.findElement(RelativeLocator.with(By.tagName("input")).above(Pass)).sendKeys("suneela.nov14@gmail.com");
		
	//	WebElement below = driver.findElement(By.name("Email"));
	//	driver.findElement(RelativeLocator.with(By.tagName("input")).below(below)).sendKeys("suneela");
		
		
	}

	}


