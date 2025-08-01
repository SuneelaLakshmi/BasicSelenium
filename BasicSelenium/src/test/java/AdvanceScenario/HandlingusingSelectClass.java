package AdvanceScenario;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class HandlingusingSelectClass {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com");
		driver.manage().window().maximize();
		driver.findElement(By.linkText("Create new account")).click();
		
//		WebElement datelist = driver.findElement(By.id("day"));
//		Select select = new Select(datelist);
//		select.selectByIndex(9);
//		
//		WebElement monthlist = driver.findElement(By.id("month"));
//		Select sele = new Select(monthlist);
//		sele.selectByIndex(9);
//		
//		 WebElement yearlist = driver.findElement(By.name("birthday_year"));
//		 Select sel = new Select(yearlist);
//		 sel.selectByIndex(5);
		

		WebElement datelist = driver.findElement(By.id("day"));
		Select select = new Select(datelist);
		//select.selectByIndex(24);
		//select.selectByValue("30");
		//select.selectByVisibleText("15");
		
		WebElement monthlist = driver.findElement(By.id("month"));
		Select sele = new Select(monthlist);
		//sele.selectByIndex(0);
		//sele.selectByValue("10");
		//sele.selectByVisibleText("nov");
		
		 WebElement yearlist = driver.findElement(By.name("birthday_year"));
		 Select sel = new Select(yearlist);
		 //sel.selectByIndex(29);
		 //sel.selectByValue("2020");
		 //sel.selectByVisibleText("2021");
		 //-----------------------------------------------------------------------------------
		List<WebElement> allOpt = select.getOptions();
		for (WebElement opt : allOpt) 
		{
			System.out.println(opt.getText());
			
			
		}
		 
		 List<WebElement> allopt =  sele.getOptions();
		 for (WebElement opt : allopt)
		 {
			System.out.println(opt.getText());
		}
		 List<WebElement> allopti =  sel.getOptions();
		 for (WebElement opt : allopti)
		 {
			System.out.println(opt.getText());
		}
	}

}
