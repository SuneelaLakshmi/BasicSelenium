package practice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class LaunchingEmptyBrowser {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//String key ="webdriver.chrome.driver";
	//	String value ="./src/main/resources/chromedriver.exe";
	//	System.setProperty(key,value);
	//	WebDriver driver=new ChromeDriver();)
   //WebDriverManager.edgedriver().setup();
   //WebDriver driver = new EdgeDriver();
      //driver.get("https://amazon.in");
WebDriverManager.chromedriver().setup();
WebDriver driver = new ChromeDriver();
	}


}
