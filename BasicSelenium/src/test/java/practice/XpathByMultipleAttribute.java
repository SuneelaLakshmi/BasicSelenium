package practice;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathByMultipleAttribute {

	public static void main(String[] args) {
             ChromeDriver driver = new ChromeDriver();
             driver.get("https://www.amazon.in");
             driver.manage().window().maximize();
            // driver.findElement(By.xpath("//input[@type='text' and @id='twotabsearchtextbox']")).sendKeys("Mobile");
             //driver.findElement(By.xpath("//a [@href='/minitv?ref_=nav_avod_desktop_topnav'  and text() ='MX Player']")).click();
             
             
             
	}

}
