package base;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import utils.ExcelRelated;

public class LoginWithExcel {
	
	public WebDriver driver;
	
	public LoginWithExcel(WebDriver driver) {
		this.driver=driver;
	}
	
	
	public void loginTestTest() throws EncryptedDocumentException, IOException {
		String username=ExcelRelated.getData("sheetOne", 1, 1);
		String password=ExcelRelated.getData("sheetOne", 1, 2);
		
		System.out.print(username+"-"+password);
		
		WebElement user=driver.findElement(By.xpath(""));
		user.sendKeys(username);
		
		
	}

}
