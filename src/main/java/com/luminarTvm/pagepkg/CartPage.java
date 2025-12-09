package com.luminarTvm.pagepkg;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CartPage {
	WebDriver driver;
	
	@FindBy(id = "cart-pane-link")
	WebElement cartbtn;
	@FindBy(xpath = "//*[@id=\"cart_contents_11277\"]/div/div/div/a")
	WebElement continuebtn;
	@FindBy(xpath = "//*[@id=\"product-254\"]/div[1]/div[1]/div/figure/img[1]")
	WebElement selectpdt;
	@FindBy(xpath = "//div[@data-sticky-button-target=\"stickyButton\"]")
	WebElement size;
	@FindBy(xpath = "//p[text()='L']")
	WebElement sizeSelection;
	
	
	@FindBy(xpath = "//div[@data-sticky-button-target=\"stickyButton\"]")
	WebElement cartSelect;
	@FindBy(xpath = "//*[@id=\"cart_summary\"]/div/div[2]/div[2]/a")
	WebElement checkoutbtn;
	@FindBy(xpath = "//*[@id=\"checkout_form_address\"]/div[2]/button")
	WebElement saveAndContinue;
	@FindBy(xpath = "//button[text()='Save and Continue']")
	WebElement saveAndContinue2;
	@FindBy(xpath = "//*[@id=\"Field-numberInput\"]")
	WebElement cardNo;
	@FindBy(name = "expiry")
	WebElement cardNoExpiry;
	@FindBy(xpath = "//button[@id='checkout-payment-submit']")
	WebElement paynow;
	
	
	public CartPage(WebDriver driver) {
		// TODO Auto-generated constructor stub
		PageFactory.initElements(driver, this);
	}

	public void addToCart() throws InterruptedException {
	
		selectpdt.click();
		Thread.sleep(2000);
		size.click();
		sizeSelection.click();
		
		Thread.sleep(2000);
		cartSelect.click();
		checkoutbtn.click();
		Thread.sleep(2000);
		saveAndContinue.click();
		Thread.sleep(2000);
		saveAndContinue2.click();		
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0, document.body.scrollHeight)");
		Thread.sleep(2000);
		paynow.click();
	}
	
	
	

}
