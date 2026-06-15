package testcases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import base.BaseTest;
import io.github.bonigarcia.wdm.WebDriverManager;

public class MyFirstTest extends BaseTest{

	@Test(dataProvider="testdata")
	public static void LoginTest(String username, String  password) throws InterruptedException {

		//driver.findElement(By.linkText(loc.getProperty("signin_link"))).click();
		Thread.sleep(2000);
		driver.findElement(By.id(loc.getProperty("email_feild"))).sendKeys(username); //locators --properties
		driver.findElement(By.id(loc.getProperty("next_button"))).click();
		Thread.sleep(1000);
		driver.findElement(By.id(loc.getProperty("Password_feild"))).sendKeys(password);
		driver.findElement(By.xpath(loc.getProperty("login_next_button"))).click();

	}
	@DataProvider(name="testdata")
	public Object[][] tData()
	{
		return new Object[][] {
			{"sujithafresher@gmail.com","hinnu@0803"},
				{"sujithafresher@gmail.com","hinnu@0803"},
				{"sujithafresher@gmail.com","hinnu@0803"},
					{"sujithafresher@gmail.com","Chinnu@0803"},
		}
			;	
	}
		
}
