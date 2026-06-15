package testcases;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Emaillimit {

	@SuppressWarnings("deprecation")
	public static void main(String[] args) throws InterruptedException {
		WebDriverManager.chromedriver().setup();
		ChromeOptions opt = new ChromeOptions();
		opt.addArguments("--remote-allow-origins=*");
		// Launching the browser
		ChromeDriver driver = new ChromeDriver(opt);

		driver.get("https://platform.votigo.com/fbsweeps/sweeps/Testsweepforautomation");
		driver.manage().window().maximize();

		driver.findElement(By.id("SweepuserentryFirstName")).sendKeys("Rohith");
		driver.findElement(By.id("SweepuserentryLastName")).sendKeys("Sannithi");
		driver.findElement(By.id("SweepuserentryEmail")).sendKeys("14@gmail.com");
		driver.findElement(By.id("SweepuserentryEmailConfirm")).sendKeys("14@gmail.com");
		driver.findElement(By.id("SweepuserentryDob")).click();

		// selecting year 1990 from year dropdown
		WebElement yr = driver.findElement(By.xpath("//select[@class='ui-datepicker-year']"));
		Select se = new Select(yr);
		se.selectByValue("1990");

		// selecting month decemeber from month dropdown
		WebElement mon = driver.findElement(By.xpath("//select[@class='ui-datepicker-month']"));
		Select se2 = new Select(mon);
		se2.selectByVisibleText("Dec");
		driver.findElement(By.xpath("//a[normalize-space()='13']")).click();

		driver.findElement(By.id("SweepuserentryRules")).click();
		driver.findElement(By.xpath("//input[@value='Submit']")).click();

		// validating the error while duplicate email ID given

		String s1 = "You have reached your daily entry limit.";
		WebElement val1 = driver.findElement(By.id("flashMessage"));
		String v = val1.getText();
		System.out.println(v);

		// wait for 10 seconds
		Thread.sleep(5000);

		// Comparing error message
		if (v.equals(s1)) {
			System.out.println("Error message displayed since email ID is provided second time");
		} 
		else {
			System.out.println("Form submitted successfully since email ID is not provided earlier today");
		}
		driver.quit();

	}

}
