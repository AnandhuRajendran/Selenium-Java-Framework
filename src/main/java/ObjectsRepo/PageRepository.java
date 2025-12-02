package ObjectsRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PageRepository {
	
	WebDriver driver;

	public PageRepository(WebDriver driver) {

		this.driver = driver;
		PageFactory.initElements(driver, this);

	}
	
		//Login
		@FindBy(xpath = "//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[1]/div/div[2]/input") public WebElement tbx_UserName;
		@FindBy(xpath = "//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[2]/div/div[2]/input") public WebElement tbx_Password;
		@FindBy(xpath = "//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[3]/button") public WebElement btn_Login;
	
}
