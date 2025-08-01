package AdvanceScenario;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BigBasket {

	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.bigbasket.com/");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("(//input[@placeholder='Search for Products...'])[2]")).sendKeys("Mangoes");
		Thread.sleep(2000);
		List<WebElement> allmangoes = driver.findElements(By.xpath("//span[@class=\"Label-sc-15v1nk5-0 QuickSearch___StyledLabel2-sc-rtz2vl-7 gJxZPQ gFDEBU\"]"));
		int count=0;
		for (WebElement mangoes: allmangoes) {
			System.out.println(mangoes.getText());
			count++;
			if (mangoes.getText().contains("Alphonso Mango - Badami"))
			{
				Thread.sleep(2000);
				mangoes.click();
				
			}
			
		}
		System.out.println("total mangoes-->"+count);
	}

}
