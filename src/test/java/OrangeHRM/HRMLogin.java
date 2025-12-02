package OrangeHRM;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.NoSuchElementException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import org.testng.Assert;

import ObjectsRepo.PageRepository;
import utility.ActionKeywords;
//import utility.ActionKeywords;
import utility.DriverLaunch;

public class HRMLogin {

	public WebDriver driver;
	DriverLaunch browser = new DriverLaunch();
	Properties prop = new Properties();
	ActionKeywords action = new ActionKeywords();
	PageRepository repo;
	WebDriverWait wait;
	

	@BeforeTest
	public void launchApp() throws IOException, InterruptedException {

		driver = browser.LaunchURL("Chrome");
		repo = new PageRepository(driver);
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}
//
////*****************************************************************************************************************************************************

	@Test(priority = 1, enabled = true)
	public void Login() throws Throwable {

		FileInputStream inputStream = new FileInputStream(
				"C:\\Users\\namit\\eclipse-workspace\\Selenium Framework\\src\\test\\resources\\Properties\\testdata.properties");
		prop.load(inputStream);
		System.out.println("Driver Launched");
		wait.until(ExpectedConditions.visibilityOf(repo.tbx_UserName));
		
		action.EnterText(repo.tbx_UserName, prop.getProperty("Username"));
		action.EnterText(repo.tbx_Password, prop.getProperty("Password"));
		action.Click(repo.btn_Login, driver);
		
	//Verify the Page title
		
		Assert.assertEquals(driver.getTitle(), "OrangeHRM", "Login failed or wrong page title!");
			
	}
////*****************************************************************************************************************************************************	

	@AfterTest
	public void afterTest() throws InterruptedException {

		Thread.sleep(3000);
		driver.close();
	}

}
