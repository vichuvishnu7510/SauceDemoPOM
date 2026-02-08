package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.Base;
import pages.CartPage;
import pages.CheckoutPage;
import pages.InventoryPage;
import pages.LoginPage;
import pages.OrderConfirmation;

public class FullTest extends Base{
  @Test
  public void fullTest(){
	  
	  LoginPage loginpage= new LoginPage(driver);
	  loginpage.login("standard_user", "secret_sauce");
	  
	  InventoryPage inventory= new InventoryPage(driver);
	  inventory.addBackPack();
	  inventory.cartIcon();
	  
	  CartPage cart= new CartPage(driver);
	  cart.checkout();
	  
	  CheckoutPage checkout= new CheckoutPage(driver);
	  checkout.checkout("vishnu","s","526367");
	  checkout.cont();
	  
	  
	  OrderConfirmation order= new OrderConfirmation(driver);
	  Assert.assertEquals(order.getSuccessMsg(),"Thank you for your order!");;
	  
	  
	  
			  
	  
  }
}
