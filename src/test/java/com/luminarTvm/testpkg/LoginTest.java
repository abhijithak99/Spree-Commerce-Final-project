package com.luminarTvm.testpkg;

import java.io.IOException;

import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.luminarTvm.basepkg.BaseClass;
import com.luminarTvm.pagepkg.LoginPage;
import com.luminarTvm.utilpkg.UtilClass;

public class LoginTest extends BaseClass{
	@Test
	public void testLoginVerification() throws InterruptedException, IOException {
		LoginPage log=new LoginPage(driver);
		String xl="C:\\Users\\Abhijith A K\\Downloads\\Untitled spreadsheet (4).xlsx";
		String sheet="login";
		int rowCount = UtilClass.getRowCount(xl, sheet);
		
		System.out.println(rowCount);
		
		for(int i=1;i<=rowCount;i++) {
			log.openLoginPage();
			int cellCount=UtilClass.getCellCount(xl, sheet, i);
			System.out.println("cell count: "+cellCount);
			
			for(int j=0;j< cellCount; j+=2) {
				String email=UtilClass.getCellValue(xl, sheet, i, j);
				System.out.println("email: "+email);
				String password=UtilClass.getCellValue(xl, sheet, i, j+1);
				System.out.println("password: "+password);
				log.setValues(email,password);
				log.clickLogin();
				Thread.sleep(2000);
				
				String act_title=driver.getCurrentUrl();
				String exp_title="https://demo.spreecommerce.org/";
				if(act_title.equals(exp_title)) {
					System.out.println("Login successfully verified");
					test.log(Status.PASS, "Unexpected failure for user");
					String screenshotPath = screenshotMethod(driver, "Login fail");
					test.addScreenCaptureFromPath(screenshotPath);
					Thread.sleep(2000);
					//log.openLoginPage();
					log.logout();
				}else {
					System.out.println("Login verification failed");
					test.log(Status.FAIL, "Unexpected failure for user");
					String screenshotPath = screenshotMethod(driver, "Login fail");
					test.addScreenCaptureFromPath(screenshotPath);
				}
				
			}
			driver.get("https://demo.spreecommerce.org/");
		}
	}
		
	

}
