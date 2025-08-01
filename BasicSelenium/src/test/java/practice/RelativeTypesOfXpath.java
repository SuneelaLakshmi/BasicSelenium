package practice;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class RelativeTypesOfXpath {

	public static void main(String[] args) {
		 ChromeDriver driver = new ChromeDriver();
		 driver.manage().window().maximize();
		driver.get("https://www.amazon.in");
		 //driver.get("http://www.flipkart.com");
		//1.Atribute--->//htmltag[@AttributeName='AttributeValue']
		 
		 // driver.findElement(By.xpath("//input[@aria-label='Search Amazon.in']")).sendKeys("Bluethooth");
		 //driver.findElement(By.xpath("//input[@type='submit]")).click();
		 
		 //2.visible text--->//htmltag[text()='visibletext']
		 driver.findElement(By.xpath("//a[text()='New Releases']")).click();
		// driver.findElement(By.xpath("//a[text()='Mobiles']")).click();
		 
		
		 //3.Xpath contains attribute--->//htmltag[contains(Attribute,'Attributevalue')]
		// driver.findElement(By.xpath("//input[contains(@placeholder,'Search Amazon.in')]")).sendKeys("Bluetooth");
		 
	
		 //4.xpath contains visible text()	 ---->//html tag[contains(text(),'visibletext')]
		 //driver.findElement(By.xpath("//a[contains(text(),'MX Player')]")).click();
		 
	}

}
