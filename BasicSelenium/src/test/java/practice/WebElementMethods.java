package practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebElementMethods {

	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		//driver.get("http://www.flipkart.com");
		//driver.get("http://www.saucedemo.com");
		driver.manage().window().maximize();
		
		//driver.findElement(By.name("q")).sendKeys("book");
		//driver.findElement(By.cssSelector("[type='submit']")).click();
		
		//OR
		//SUBMIT
		  //WebElement searchbar = driver.findElement(By.name("q"));
		  //searchbar.sendKeys("blueetooth");
		 // searchbar.submit();
		
	//	WebElement userTextField = driver.findElement(By.id("user-name"));
		//userTextField.sendKeys("standard_user");
	//	userTextField.clear();
	//	userTextField.sendKeys("problem_user");
	
	//----------------------------------------------------------	
//		driver.get("http://www.facebook.com");
//		WebElement Fblogo = driver.findElement(By.xpath("//img[@class='fb_logo _8ilh img']"));
//		if( Fblogo.isDisplayed())
//		{
//			System.out.println("logo displayed");
//		}
//		else
//		{
//			System.out.println("logo not displayed");
//		}
//		WebElement ele = driver.findElement(By.xpath("//a[text()='Create new account']"));
//		if(ele.isEnabled())
//		{
//			ele.click();
//		}
//		else
//		{
//			System.out.println("elementis not enabled");
			
//		}
//		Thread.sleep(2000);
//		WebElement radiobutton = driver.findElement(By.xpath("//input[@value='1']"));
//		radiobutton.click();
//		if(radiobutton.isSelected())
//		{
//			System.out.println("radio button is selected");
//		}
//		else
//		{
//			System.out.println("radio button is not selected");
//		}
	//-------------------------------------------------------	
	//	driver.get("http://www.facebook.com");
	//    WebElement ele = driver.findElement(By.linkText("ಕನ್ನಡ"));
	//	System.out.println(ele.getLocation().getX());
	//	System.out.println(ele.getLocation().getY());
		
	//	System.out.println(ele.getSize().getHeight());
	//	System.out.println(ele.getSize().getWidth());
		
	//	System.out.println(ele.getRect().getX());
	//	System.out.println(ele.getRect().getY());
	//	System.out.println(ele.getRect().getHeight());
	//	System.out.println(ele.getRect().getWidth());
	//----------------------------------------------------------------------------
		
	//	driver.get("http://www.facebook.com");
		//String name = driver.findElement(By.cssSelector("[title='Log in to Facebook']")).getTagName();
		//System.out.println(name);
		//WebElement ele = driver.findElement(By.cssSelector("[alt='Facebook']"));
		//System.out.println(ele.getAttribute("class"));
		//System.out.println(ele.getDomAttribute("alt"));
	//------------------------------------------------------------------------------------------------
	
		
		//driver.get("http://www.flipkart.com");
		//WebElement ele = driver.findElement(By.xpath("//span[.='Grocery']"));
		//System.out.println(ele.getDomProperty("childElementCount"));
		//System.out.println(ele.getDomProperty("baseURI"));
		//System.out.println(ele.getDomProperty("className"));
		//System.out.println(ele.getCssValue("font-size"));
		//System.out.println(ele.getCssValue("color"));
	//	--------------------------------------------------------------------------
		driver.get("http://www.amazon.in");
//		WebElement ele = driver.findElement(By.name("field-keywords"));
//		System.out.println(ele.getAccessibleName());
//		System.out.println(ele.getAriaRole());
//		WebElement ele1 = driver.findElement(By.cssSelector("[href='/minitv?ref_=nav_avod_desktop_topnav']"));
//		System.out.println(ele1.getAccessibleName());
//		System.out.println(ele1.getAriaRole());
		
		driver.findElement(By.name("field-keywords")).sendKeys("puma tshirt");
		driver.findElement(By.cssSelector("[type=\"submit\"]")).click();
		String price = driver.findElement(By.xpath("(//span[@class='a-price-whole'])[1]")).getText();
	System.out.println(price);
	}
	

}
