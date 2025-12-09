package com.luminarTvm.testpkg;

import org.testng.annotations.Test;

import com.luminarTvm.basepkg.BaseClass;
import com.luminarTvm.pagepkg.LoginPage;
import com.luminarTvm.pagepkg.ProductPage;

public class ProductTest extends BaseClass{
	
	@Test
	public void verifyProduct() throws InterruptedException {
		LoginPage log = new LoginPage(driver);
		ProductPage page = new ProductPage(driver);
		log.openLoginPage();
		log.setValues("abhijithkavitha321@gmail.com", "thiruvathira123");
		log.clickLogin();
		Thread.sleep(2000);
		page.shopall();
		Thread.sleep(2000);
		page.printProduct();
	}
	

}
