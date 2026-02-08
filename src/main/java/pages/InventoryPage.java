package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class InventoryPage {
	private WebDriver driver;
	
	private By addBackPack= By.id("add-to-cart-sauce-labs-backpack");
	private By cartIcon= By.className("shopping_cart_link");
	
	public InventoryPage(WebDriver driver) {
		this.driver=driver;
		
	}
	
	public void addBackPack() {
		driver.findElement(addBackPack).click();
	}
	
	public void cartIcon() {
		driver.findElement(cartIcon).click();
	}

}
