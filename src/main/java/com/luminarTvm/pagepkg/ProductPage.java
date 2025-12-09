package com.luminarTvm.pagepkg;

import java.util.List;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductPage {
	WebDriver driver;
	
	@FindBy(xpath = "//div[@data-editor-name=\"Shop All\"]")
	WebElement shopall;
	@FindBy(css=".product-card-inner") List<WebElement> products;
	//@FindBy(xpath="//input[@name=\"commit\"]") WebElement save;
	@FindBy(name = "button")
	WebElement wishlistbtn;
	
	public ProductPage(WebDriver driver) {
		// TODO Auto-generated constructor stub
		PageFactory.initElements(driver, this);
	}
public void shopall() {
	shopall.click();
}
	public void printProduct() throws InterruptedException {
		Thread.sleep(2000);
		//save.click();
//		JavascriptExecutor js = (JavascriptExecutor)driver;
//		  js.executeScript("window.scrollBy(0, document.body.scrollHeight)");
		System.out.println(products.size());
		for(WebElement items:products) {
			System.out.println(items.getText());
			//wishlistbtn.click();
			
		}
		
		
	}

}
