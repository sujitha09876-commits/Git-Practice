package testcase;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;
import base.BaseTest;

public class Testfw extends BaseTest {

	@Test
	public static void LoginTest() throws InterruptedException {
		
		WebDriverWait wait = new WebDriverWait(driver, 10);
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"outlined-adornment-email-login\"]")));
		driver.findElement(By.xpath("//*[@id=\"root\"]/div/div/div/div[1]/div/div/div/div/div/div[3]/form/div[4]/div/button"))
				.click();

		// wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"root\"]/div/div/div/div[1]/div/div/div/div/div/div[3]/form/div[4]/div/button")));
		// driver.findElement(By.xpath("//*[@id=\"root\"]/div/div/div/div[1]/div/div/div/div/div/div[3]/form/div[4]/div/button")).click();

		Thread.sleep(10000);
		String title = driver.getTitle();
		System.out.println("Page title is:" + title);
	}
}
