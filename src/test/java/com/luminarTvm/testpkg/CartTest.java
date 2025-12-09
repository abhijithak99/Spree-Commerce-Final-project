package com.luminarTvm.testpkg;

import org.testng.annotations.Test;

import com.luminarTvm.basepkg.BaseClass;
import com.luminarTvm.pagepkg.CartPage;
import com.luminarTvm.pagepkg.LoginPage;
import com.luminarTvm.pagepkg.ProductPage;

public class CartTest extends BaseClass{
	@Test
	public void verifyAddToCart() throws InterruptedException {
		LoginPage log = new LoginPage(driver);
		ProductPage page = new ProductPage(driver);
		CartPage cart = new CartPage(driver);
		log.openLoginPage();
		log.setValues("abhijithkavitha321@gmail.com", "thiruvathira123");
		log.clickLogin();
		page.shopall();
		cart.addToCart();
		
	}

}
