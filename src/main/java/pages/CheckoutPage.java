package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage {
	
	private WebDriver driver;
	private By first= By.id("first-name");
	private By last= By.id("last-name");
	private By postal= By.id("postal-code");
	
	
	public CheckoutPage(WebDriver driver) {
		this.driver=driver;
		
	}
	
	public void checkout(String f, String l, String p){
		driver.findElement(first).sendKeys(f);
		driver.findElement(last).sendKeys(l);
		driver.findElement(postal).sendKeys(p);


	}
	
	public void cont() {
		driver.findElement(By.id("continue")).click();
		driver.findElement(By.xpath("//*[@id=\"finish\"]")).click();
	}

}
