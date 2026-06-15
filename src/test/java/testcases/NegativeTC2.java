package testcases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class NegativeTC2 {

	public static void main(String[] args) throws InterruptedException {
		WebDriverManager.chromedriver().setup();
		ChromeOptions opt = new ChromeOptions();
		opt.addArguments("--remote-allow-origins=*");
		// Launching the browser
		ChromeDriver driver = new ChromeDriver(opt);
		
		driver.get("https://platform.votigo.com/fbsweeps/sweeps/Testsweepforautomation");
		driver.manage().window().maximize();
		
		//*****Submitting the form without providing Date of Birth*****
		
		
		driver.findElement(By.id("SweepuserentryFirstName")).sendKeys("Rohith");
		driver.findElement(By.id("SweepuserentryLastName")).sendKeys("Sannithi");
		driver.findElement(By.id("SweepuserentryEmail")).sendKeys("14@gmail.com");
		driver.findElement(By.id("SweepuserentryEmailConfirm")).sendKeys("14@gmail.com");
		
//		//Selecting date in calendar
//		driver.findElement(By.id("SweepuserentryDob")).click();
//		
//		//selecting year 1990 from year dropdown
//		WebElement yr = driver.findElement(By.xpath("//select[@class='ui-datepicker-year']"));
//		Select se =  new Select(yr);
//		se.selectByValue("1990");
//		
//		//selecting month decemeber from month dropdown
//				WebElement mon = driver.findElement(By.xpath("//select[@class='ui-datepicker-month']"));
//				Select se2 =  new Select(mon);
//				se2.selectByVisibleText("Dec");
//		driver.findElement(By.xpath("//a[normalize-space()='13']")).click();
		
		
		//Clicking checkbox of terms acceptance
		driver.findElement(By.id("SweepuserentryRules")).click();
		
		//click submit
		driver.findElement(By.xpath("//input[@value='Submit']")).click();
		
		Thread.sleep(5000);
		
		//validating the Error message
		String s = "Please enter your date of birth.";
		WebElement val = driver.findElement(By.xpath("//span[normalize-space()='Please enter your date of birth.']"));
		System.out.println(val.getText());
		if(val.getText() != s) {
			System.out.println("Cannot proceed because DOB is not provided");
		}
		else
		{System.out.println("Details captured");
		}
		
		driver.quit();

	}

}
