package tests;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import base.Base;
import pages.LoginPage;

public class Login extends Base{
	LoginPage loginpage;
	
  @Test
  public void login() {
	  loginpage=new LoginPage(driver);
	  loginpage.login("standard_user","secret_sauce");
	  
  }
}
