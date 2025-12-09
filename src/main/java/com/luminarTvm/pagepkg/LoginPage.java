package com.luminarTvm.pagepkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	WebDriver driver;
	
	@FindBy(xpath = "//*[@id=\"section-21057\"]/header/nav/div/div/div[3]/div[2]/button")
	WebElement loginLink;
	@FindBy(name = "user[email]")
	WebElement emailField;
	@FindBy(id = "user_password")
	WebElement passwordField;
	@FindBy(name = "user[remember_me]")
	WebElement rememberMeCheck;
	@FindBy(xpath = "//*[@id=\"login\"]/div/div/a[2]")
	WebElement forgotPasswordLink;
	@FindBy(id = "login-button")
	WebElement loginButton;
	@FindBy(xpath="//button[text()='Log out']") WebElement logout;
	public LoginPage(WebDriver driver) {
		// TODO Auto-generated constructor stub
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public void openLoginPage() throws InterruptedException {
		Thread.sleep(2000);
		loginLink.click();
	}
	
	public void setValues(String email, String password) {
		emailField.sendKeys(email);
		passwordField.sendKeys(password);
	}
	public void clickLogin() {
		loginButton.click();
	}
	public void clickRememberMe() {
		rememberMeCheck.click();
	}
	
	public void clickForgotPassword() {
		forgotPasswordLink.click();
	}
	public void logout() {
		driver.findElement(By.xpath("//a[@href=\"/account\"][1]")).click();
		logout.click();
	}
	
}
