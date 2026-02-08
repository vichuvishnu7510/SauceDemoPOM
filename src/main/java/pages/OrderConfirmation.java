package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class OrderConfirmation {
	private WebDriver driver;
	
	private By successMsg = By.className("complete-header");
	
	public OrderConfirmation(WebDriver driver) {
		this.driver=driver;
	}
	
	public String getSuccessMsg() {
		return driver.findElement(successMsg).getText();
		
	}

}
