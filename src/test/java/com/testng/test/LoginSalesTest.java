package com.testng.test;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.testng.base.BaseTest;
import com.testng.page.LoginSalesPage;
import com.testng.page.UserMenuPage;
import com.testng.utilities.ScreenShot;

public class LoginSalesTest extends BaseTest{
	WebDriver driver;
	LoginSalesPage loginSalesPage;
	ScreenShot screenShot;
	UserMenuPage userMenuPage;
	String name;
	
	@BeforeMethod
	public void beforeMethod(){
		driver = launchApplication();
		loginSalesPage =  new LoginSalesPage(driver);
		userMenuPage =  new UserMenuPage(driver);
		screenShot=new ScreenShot();
	}
	
	@AfterMethod
	public void afterMethod() {
		//take screenShot
		screenShot.takescreenshot(driver,name);
		//close the application
		closeApplication();
	}
	
	@Test
	public void loginWithoutPassword() {
		//get the name of  the method
		name= new Object(){}.getClass().getEnclosingMethod().getName();
		//Enter Email id in Sales Force Login Page
		loginSalesPage.enterLoginEmail("hemamtskec827@agentforce.com");
		//Click Login Button
		loginSalesPage.clickLoginButton();
		//Validate Error Message
		
		String actualError = loginSalesPage.errorMesssage();
		System.out.println(actualError);
		String expectedError = "Error: Please enter your password.";
		Assert.assertEquals(actualError, expectedError);
				
	}
	
	@Test
	public void validateLoginErrorMessage() {
				//get the name of  the method
				name= new Object(){}.getClass().getEnclosingMethod().getName();
				//Enter Email id in Sales Force Login Page
				loginSalesPage.enterLoginEmail("123"); 
				//Enter Password
				loginSalesPage.enterLoginPassword("22131");
				//Click Login Button
				loginSalesPage.clickLoginButton();
				
				//Validate Error Message
				String actualError = loginSalesPage.errorMesssage();
				System.out.println(actualError);
				String expectedError = "Error: Please check your username and password. If you still can't log in, contact your Salesforce administrator.";
				Assert.assertEquals(actualError, expectedError);
	}
	
	@Test
	public void loginToSalesForce() {
		//get the name of  the method
		name= new Object(){}.getClass().getEnclosingMethod().getName();
		//Enter Email id in Sales Force Login Page
		loginSalesPage.enterLoginEmail("hemamtskec827@agentforce.com"); 
		//Enter Password
		loginSalesPage.enterLoginPassword("hema1234");
		//Click Login Button
		loginSalesPage.clickLoginButton();
		//Click verify
		loginSalesPage.verifyLogin();
		//Validate
		Boolean resultHomeTab = loginSalesPage.homeTabValidate();
		Assert.assertTrue(resultHomeTab);
	}
	
	@Test
	public void loginRememberMe() {
		//get the name of  the method
		name= new Object(){}.getClass().getEnclosingMethod().getName();
		//Enter Email id in Sales Force Login Page
		loginSalesPage.enterLoginEmail("hemamtskec827@agentforce.com"); 
		//Enter Password
		loginSalesPage.enterLoginPassword("hema1234");
		//Click remember me checkbox
		loginSalesPage.clickCheckBox();
		//Click Login Button
		loginSalesPage.clickLoginButton();
		//Click verify
		loginSalesPage.verifyLogin();
		//Validate
		Boolean resultHomeTab = loginSalesPage.homeTabValidate();
		Assert.assertTrue(resultHomeTab);
		
		//click User Menu dropdown 
		userMenuPage.clickUserNavButton();
		//Click logout option
		userMenuPage.clickLogout();
		
		//Validate username
		String actualUserName = loginSalesPage.userNameValidate();
		String expectedUserName = "hemamtskec827@agentforce.com";
		Assert.assertEquals(actualUserName, expectedUserName);
		
		//Validate checkbox
		Boolean resultCheckBox = loginSalesPage.validateCheckBox();
		Assert.assertTrue(resultCheckBox);
	}
	
	@Test
	public void forgotPassword() {
		//get the name of  the method
		name= new Object(){}.getClass().getEnclosingMethod().getName();
		//Click forgot password
		loginSalesPage.clickForgotPassword();
		//Enter username
		loginSalesPage.enterUserNameEmail("hemamtskec827@agentforce.com");
		//Click continue
		loginSalesPage.clickContinueButton();
		//Validate Message
		String actualMessage = loginSalesPage.forgotPwdMesssage();
		String expectedMessage = "Check Your Email";
		Assert.assertEquals(actualMessage, expectedMessage);
		
	}
	
	
	
	

}
