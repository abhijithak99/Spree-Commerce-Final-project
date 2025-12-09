package com.luminarTvm.pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	WebDriver driver;
	
	@FindBy(name = "q")
	WebElement searchBox;
	@FindBy(id = "open-search")
	WebElement searchButton;
	@FindBy(xpath = "//*[@id=\"section-21057\"]/header/nav/div/div/div[3]/div[2]")
	WebElement accountButton;
	@FindBy(name = "button")
	WebElement localizationButton;
	@FindBy(id = "cart-pane-link")
	WebElement cartButton;
	@FindBy(id = "header-logo")
	WebElement logo;
	
	public HomePage(WebDriver driver) {
		// TODO Auto-generated constructor stub
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public boolean isLogoDisplayed() {
		return logo.isDisplayed();
	}
	
	public void searchProduct(String name) {
		searchButton.click();
		searchBox.sendKeys("Bag");
	}
	
	public void clickAccountButton() {
		accountButton.click();
	}
	
	public void clickLocalizationButton() {
		localizationButton.click();
	}
	
	public void clickCartButton() {
		cartButton.click();
	}
	
	public String getHomePageTitle() {
		return driver.getTitle();
	}
	
	
	

}

