package com.luminarTvm.testpkg;


import org.testng.annotations.Test;

import com.luminarTvm.basepkg.BaseClass;
import com.luminarTvm.pagepkg.LoginPage;
import com.luminarTvm.pagepkg.SignUpPage;
import com.luminarTvm.utilpkg.UtilClass;

public class SignUpTest extends BaseClass {
	@Test
	public void testSignUpVerification() throws InterruptedException {
		LoginPage lp=new LoginPage(driver);
		SignUpPage signup = new SignUpPage(driver);
		String xl="C:\\Users\\Abhijith A K\\Downloads\\Untitled spreadsheet (6).xlsx";
		String sheet="signup";
		int rowCount = UtilClass.getRowCount(xl, sheet);
		System.out.println(rowCount);
		
		for(int i=1;i<=rowCount;i++) {
			lp.openLoginPage();
			signup.openSignUpPage();
			
			
				String email=UtilClass.getCellValue(xl, sheet, i, 0);
				System.out.println("email: "+email);
				String pwd=UtilClass.getCellValue(xl, sheet, i, 1);
				System.out.println("password: "+pwd);
				String confirmpwd=UtilClass.getCellValue(xl, sheet, i, 2);
				System.out.println("Confirmed password: "+confirmpwd);
				Thread.sleep(2000);
				
				signup.setValues(email,pwd,confirmpwd);
				Thread.sleep(2000);
				signup.clickSignUp();
				
				String actualError = signup.getEmailTokenError();
				System.out.println("Error message: " +actualError);
				
				
				String mismatchError = signup.getPasswordMismatchError();
				System.out.println("Password mismatch error: "+ mismatchError);
				
				signup.clickLogo();
				Thread.sleep(2000);
				driver.navigate().refresh();
				Thread.sleep(2000);
				signup.clickLogo();
				Thread.sleep(2000);
				
			}
		}
	}

