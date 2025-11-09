package base;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class MainClass {
	
	WebDriver driver;
	
	@BeforeMethod
	public void setUp() {
		driver= WebDriverRelated.getDriver();
	}
	
	@Test(priority=1)
	public void loginTest() {
		driver.get("https://www.tutorialspoint.com/selenium/practice/webtables.php?utm_source=chatgpt.com");
		LoginPage object=new LoginPage(driver);
		object.loginPage();
	}
	
	@AfterMethod
	public void testDown() {
		driver.quit();
	}

}
