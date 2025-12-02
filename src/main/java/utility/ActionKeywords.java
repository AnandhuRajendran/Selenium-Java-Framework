package utility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ActionKeywords {
	
	public void Click(WebElement element, WebDriver driver) throws InterruptedException {
		
		element.click();
		Thread.sleep(2000);
	}
	
	public void EnterText(WebElement element, String text) throws InterruptedException {
		
		element.sendKeys(text);
		
	}

}
