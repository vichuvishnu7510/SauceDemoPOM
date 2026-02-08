package tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.Base;
import pages.InventoryPage;
import pages.LoginPage;

public class AddToCart extends Base {
  @Test
  public void addBackPack() {
	  
	  LoginPage loginpage=new LoginPage(driver);
	  loginpage.login("standard_user","secret_sauce");
	  
	  InventoryPage product= new InventoryPage(driver);
	  product.addBackPack();
	  String count= driver.findElement(By.className("shopping_cart_badge")).getText();
	  
	  Assert.assertEquals(count,"1");
  }
}
