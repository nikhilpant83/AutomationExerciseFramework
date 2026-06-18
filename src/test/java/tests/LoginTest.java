package tests;

import org.testng.annotations.Test;

import base.BaseClass;
import pages.HomePage;
import pages.LoginPage;

public class LoginTest extends BaseClass{
	
	@Test
	
	public void verifyLogin() {
		
		HomePage home = new HomePage(driver);
		
		home.clickLogin();
		
		LoginPage login = new LoginPage(driver);
		
		login.login("nikhilpant@gmail.com", "Nikhil@122");
		
		
	}
	
	
}
