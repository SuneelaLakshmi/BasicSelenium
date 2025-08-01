package frameworks;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import POM.FlipKartPage;

public class POMImp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.flipkart.com");
		driver.manage().window().maximize();
		
		//implemented using getters
//		FlipKartPage page = new FlipKartPage(driver);
//		page.getSearchBar().sendKeys("puma");
//		page.getSearchIcon().click();
		
		//implemented using Business Logics
		FlipKartPage page = new FlipKartPage(driver);
		page.searchPrd("Nike");
		
	}

	}

