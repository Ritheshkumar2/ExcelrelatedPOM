package base;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import utils.PropertiesRelated;

public class MainClassTwo {

WebDriver driver;
	
	@BeforeMethod
	public void setUp() {
		driver= WebDriverRelated.getDriver();
	}
	
	@Test(priority=1)
	public void loginTest() {
		driver.get("https://www.orangehrm.com/en/book-a-free-demo");
		LoginPage object=new LoginPage(driver);
		object.loginPage();
		System.out.println("");
		String browser = PropertiesRelated.getProperty("browserInfo");
		System.out.println(browser);

	}
	
	@AfterMethod
	public void testDown() {
		driver.quit();
	}
}
