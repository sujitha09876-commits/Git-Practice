package testcases;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Submitform {

	public static void main(String[] args) throws InterruptedException {

		
		WebDriverManager.chromedriver().setup();
		ChromeOptions opt = new ChromeOptions();
		opt.addArguments("--remote-allow-origins=*");
		// Launching the browser
		WebDriver driver = new ChromeDriver(opt);
		
		driver.get("https://platform.votigo.com/fbsweeps/sweeps/Testsweepforautomation");
		driver.manage().window().maximize();
		
		driver.findElement(By.id("SweepuserentryFirstName")).sendKeys("Rohith");
		driver.findElement(By.id("SweepuserentryLastName")).sendKeys("Sannithi");
		driver.findElement(By.id("SweepuserentryEmail")).sendKeys("14@gmail.com");
		driver.findElement(By.id("SweepuserentryEmailConfirm")).sendKeys("14@gmail.com");
		driver.findElement(By.id("SweepuserentryDob")).click();
		
		//selecting year 1990 from year dropdown
		WebElement yr = driver.findElement(By.className("ui-datepicker-year"));
		Select se =  new Select(yr);
		se.selectByValue("1990");
		Thread.sleep(5000); 
		
		//selecting month decemeber from month dropdown
				WebElement mon = driver.findElement(By.xpath("//select[@class='ui-datepicker-month']"));
				Select se2 =  new Select(mon);
				se2.selectByVisibleText("Dec");
		driver.findElement(By.xpath("//a[normalize-space()='13']")).click();
		
		driver.findElement(By.id("SweepuserentryRules")).click();
		driver.findElement(By.xpath("//input[@value='Submit']")).click();
		
		Thread.sleep(5000);
		
		//validating the confirmation page
		String s = "Thanks for entering the Test sweep for automation!";
		WebElement val = driver.findElement(By.id("confirmation_page_text"));
		System.out.println(val.getText());
		if(val.getText().equals(s)) {
			System.out.println("Details submitted successfully");
		}
		else
		{System.out.println("Details not captured");
		}
		
		driver.quit();
		}
				
		
	}


