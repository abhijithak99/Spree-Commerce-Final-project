package com.luminarTvm.testpkg;

import org.testng.annotations.Test;

import com.luminarTvm.basepkg.BaseClass;
import com.luminarTvm.pagepkg.HomePage;

public class HomePageTest extends BaseClass {
	@Test
	public void verifyHomePageTitle() {
		test=extent.createTest("Title verification");
		HomePage home = new HomePage(driver);
		String title = home.getHomePageTitle();
		
		test.info("Fetched the home page title: "+title);
		System.out.println("HomePage Title: "+title);
		
		if(title.equals("Expected title")) {
			test.pass("Title is correct");
		}else {
			test.fail("Title is incorrect");
		}
	}
	@Test
	public void verifyLogo() {
		test=extent.createTest("Title verification");
		HomePage home = new HomePage(driver);
		if (home.isLogoDisplayed()) {
			System.out.println("Logo is displayed");
		}else {
			System.out.println("Logo is not displayed");
		}
	}
	@Test
	public void verifySearch() {
		test=extent.createTest("Title verification");
		HomePage home = new HomePage(driver);
		home.searchProduct("Bag");
		
		System.out.println("Search performed successfully");
	}
	@Test
	public void verifyAccountButton() {
		test=extent.createTest("Title verification");
		HomePage home = new HomePage(driver);
		home.clickAccountButton();
		
		System.out.println("Account button clicked");
	}
	@Test
	public void verifyLocalizationButton() {
		test=extent.createTest("Title verification");
		HomePage home = new HomePage(driver);
		home.clickLocalizationButton();
		
		System.out.println("Localization button clicked");
	}
	@Test
	public void verifyCartButton() {
		test=extent.createTest("Title verification");
		HomePage home = new HomePage(driver);
		home.clickCartButton();
		
		System.out.println("Cart button clicked"); 
	}
	
	

}
