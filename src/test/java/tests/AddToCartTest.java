package tests;

import org.testng.annotations.Test;

import base.BaseClass;
import pages.HomePage;
import pages.ProductPage;

public class AddToCartTest extends BaseClass {
	
	@Test
	
	public void addToCartTest() throws InterruptedException {
		
	HomePage home = new HomePage(driver);
	
	home.clickProducts();
	
	Thread.sleep(3000);
	ProductPage product = new ProductPage(driver);
	
	product.addProductToCart();
	

	
	}
	
}
