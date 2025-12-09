package com.luminarTvm.pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SignUpPage {
	WebDriver driver;
	
	
	@FindBy(xpath = "//a[text()='Sign Up']")
	WebElement signup;
	@FindBy(id = "user_email")
	WebElement emailField;
	@FindBy(id = "user_password")
	WebElement password;
	@FindBy(id = "user_password_confirmation")
	WebElement confirmPassword;
	@FindBy(xpath = "//input[@value=\"Sign Up\"]")
	WebElement signupbtn;
	@FindBy(id = "errorExplanation")
	WebElement emailTakenError;
	@FindBy(id = "site-logo")
	WebElement logoButton;
	@FindBy(xpath = "//*[@id=\"errorExplanation\"]")
	WebElement passwordMismatchError;
	
	public SignUpPage(WebDriver driver) {
		// TODO Auto-generated constructor stub
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public void openSignUpPage() throws InterruptedException {
		Thread.sleep(2000);
		signup.click();
	}
	
	public void setValues(String email, String pwd, String confirmpwd) {
		emailField.sendKeys(email);
		password.sendKeys(pwd);
		confirmPassword.sendKeys(confirmpwd);
	}
	
	public void clearFields() {
		emailField.clear();
		password.clear();
		confirmPassword.clear();
	}
	
	public void clickSignUp() {
		signupbtn.click();
	}
	
	public String getEmailTokenError() {
	return emailTakenError.getText();
	
	}
	
	public void clickLogo() {
		logoButton.click();
		
	}
	public String getPasswordMismatchError() {
		return passwordMismatchError.getText();
	}

}
