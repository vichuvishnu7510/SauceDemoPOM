package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
	
	private WebDriver driver;
	private By user= By.id("user-name");
	private By pass= By.id("password");
	private By button= By.id("login-button");

	
	public LoginPage(WebDriver driver) {
		this.driver=driver;
	}
	
	public void login(String username,String password) {
		driver.findElement(user).sendKeys(username);
		driver.findElement(pass).sendKeys(password);
		driver.findElement(button).click();
	}

}
