package DataDrivenTesting;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class Commondata {

	public static void main(String[] args) throws IOException {
		FileInputStream fis = new FileInputStream("./src/test/java/DataDrivenTesting/commondata.properties");
		Properties pObj=new Properties();
		pObj.load(fis);
		String Browser = pObj.getProperty("browser");
		String URL = pObj.getProperty("url");
		String USERNAME = pObj.getProperty("username");
		String PASSWORD = pObj.getProperty("password");
		System.out.println("Browser"+" "+Browser);
		System.out.println("url"+" "+URL);
		System.out.println("username"+" "+ USERNAME);
		System.out.println("password"+" "+PASSWORD);
		
	

	}

}
