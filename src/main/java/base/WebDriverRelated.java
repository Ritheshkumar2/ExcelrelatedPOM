package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebDriverRelated {
	
	private static WebDriver driver;
	
	public WebDriverRelated() {}
	
	
	public static WebDriver getDriver() 
	{
		if(driver == null) {
		driver=new ChromeDriver();
		
		}
		return driver;
	}
	
}
