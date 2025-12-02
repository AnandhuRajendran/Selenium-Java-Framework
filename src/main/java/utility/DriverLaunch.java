package utility;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;

import ObjectsRepo.PageRepository;
import io.github.bonigarcia.wdm.WebDriverManager;

public class DriverLaunch {

	WebDriver driver;
	ActionKeywords action = new ActionKeywords();
	Properties prop = new Properties();
	PageRepository repo;
	

	public WebDriver LaunchURL(String browser) throws IOException, InterruptedException {
		
		repo = new PageRepository(driver);

		
		FileInputStream inputStream = new FileInputStream(
				"C:\\Users\\namit\\eclipse-workspace\\Selenium Framework\\src\\test\\resources\\Properties\\testdata.properties");
		prop.load(inputStream);

		if (browser.equalsIgnoreCase("Chrome")) {
			WebDriverManager.chromedriver().setup();

			driver = new ChromeDriver();
			driver.get(prop.getProperty("OrangeHRM_url"));
			driver.manage().window().maximize();

			
		}
		return driver;
	}

}
