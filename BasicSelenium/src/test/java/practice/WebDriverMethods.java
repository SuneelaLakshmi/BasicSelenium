package practice;

import javax.swing.text.Position;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriver.Options;
import org.openqa.selenium.WebDriver.Window;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebDriverMethods {

	public static void main(String[] args) {
		// launching 
         WebDriver driver  = new ChromeDriver();
         driver.get("https://www.flipkart.com");
         //title
         String title = driver.getTitle();
         System.out.println(title);
         //URL
         String URL = driver.getCurrentUrl();
         System.out.println(URL);
       //feteching the source code
		String page = driver.getPageSource();
		System.out.println(page);
		
		//Options opt = driver.manage();
		//Window win = opt.window();
		//win.maximize();
		driver.manage().window().maximize();
		//driver.manage().window().minimize();
		//driver.manage().window().fullscreen();
		//Dimension size = driver.manage().window().getSize();
		//System.out.println(size.getHeight());
		//System.out.println(size.getWidth());
		 //Dimension dimension=new Dimension(500,600);
		//driver.manage().window().setSize(dimension);
		
		Point position=driver.manage().window().getPosition();
		System.out.println(position.getX());
		System.out.println(position.getY());
		Point point = new Point(500,600);
		driver.manage().window().setPosition(point);
		
         
	}

}
