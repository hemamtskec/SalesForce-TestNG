package com.testng.test;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.testng.base.BaseTest;
import com.testng.page.ContactPage;
import com.testng.page.LeadsPage;
import com.testng.page.LoginSalesPage;
import com.testng.page.UserMenuPage;
import com.testng.utilities.ScreenShot;

public class ContactTest extends BaseTest{

	WebDriver driver;
	LoginSalesPage loginSalesPage;
	ScreenShot screenShot;
	UserMenuPage userMenuPage;
	String name;
	LeadsPage leadsPage;
	ContactPage contactPage;
	
	@BeforeMethod
	public void beforeMethod(){
		driver = launchApplication();
		loginSalesPage =  new LoginSalesPage(driver);
		userMenuPage =  new UserMenuPage(driver);
		leadsPage=new LeadsPage(driver);
		contactPage =new ContactPage(driver);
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
	public void createNewContact() {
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
		//Click AllTab in home page
		leadsPage.clickAllTab();
		//Click Contact Link
		contactPage.clickContact();
		//Create New contact
		contactPage.clickNewButton();
		//Enter Last Name
		contactPage.enterLastName("XYZ");
		//Enter Acc Name
		contactPage.enterAccName(driver);
		//Click Save Button
		contactPage.saveContact();
		//Validation
		String actualContact=contactPage.validateNewContact();
		String expectedContact = "XYZ";
		Assert.assertEquals(actualContact, expectedContact, "Actual name do not match expected name.");
	}
	
	@Test
	public void createNewView() {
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
		//Click AllTab in home page
		leadsPage.clickAllTab();
		//Click Contact Link
		contactPage.clickContact();
		//Click New View
		contactPage.clickNewView();
		//Enter New View Name
		contactPage.enterViewName("Techno");
		//Enter Unique Name
		contactPage.enterUniqueName("Techno");
		//Save New View
		contactPage.clickSaveNewView();
		//Validation
		String actualView= contactPage.validateNewView();
		String expectedView="Techno";
		System.out.println(actualView);
		// Assert that option match exactly
        Assert.assertEquals(actualView, expectedView, "Actual value do not match with expected value.");
	}
	 
	@Test
	public void recentlyCreatedContact() {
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
		//Click AllTab in home page
		leadsPage.clickAllTab();
		//Click Contact Link
		contactPage.clickContact();
		//Select recent contact option
		contactPage.selectRecentContact();
		//Validation
		String actualValue= contactPage.validateRecentContact();
		String expectedValue="Recently Created";
		System.out.println(actualValue);
		// Assert that option match exactly
        Assert.assertEquals(actualValue, expectedValue, "Actual value do not match with expected value.");
		
	}
	
	@Test
	public void selectMyContacts() {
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
		//Click AllTab in home page
		leadsPage.clickAllTab();
		//Click Contact Link
		contactPage.clickContact();
		//Select my contact option
		contactPage.myContactOption();
		
		//Validation
		String actualValue= contactPage.validateMyContact();
		String expectedValue="My Contacts";
		System.out.println(actualValue);
		// Assert that option match exactly
        Assert.assertEquals(actualValue, expectedValue, "Actual value do not match with expected value.");
	}
	
	@Test
	public void clickContactName() {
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
		//Click AllTab in home page
		leadsPage.clickAllTab();
		//Click Contact Link
		contactPage.clickContact();
		//Click any Contact Name
		contactPage.clickContactName();
		//Validation
		String actualName= contactPage.validateContactName();
		String expectedName="Harry";
		System.out.println(actualName);
		// Assert that option match exactly
        Assert.assertEquals(actualName, expectedName, "Actual name do not match with expected name.");
	}
	
	@Test
	public void newViewError() {
		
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
		//Click AllTab in home page
		leadsPage.clickAllTab();
		//Click Contact Link
		contactPage.clickContact();
		//Click New View
		contactPage.clickNewView();
		//Enter Unique Name
		contactPage.enterUniqueName("EFGH");
		//Save New View
		contactPage.clickSaveNewView();
		//Validation
		String actualViewError= contactPage.validateNewViewError();
		//Expected error message
		String expectedViewError= "Error: You must enter a value";
		System.out.println(actualViewError);
		// Assert that option match exactly
        Assert.assertEquals(actualViewError, expectedViewError, "Actual error do not match with expected error.");
	}
	
	@Test
	public void viewCancelButton() {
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
		//Click AllTab in home page
		leadsPage.clickAllTab();
		//Click Contact Link
		contactPage.clickContact();
		//Click New View
		contactPage.clickNewView();
		//Enter New View Name
		contactPage.enterViewName("ABCD");
		//Enter Unique Name
		contactPage.enterUniqueName("EFGH");
		//Cancel New View
		contactPage.clickCancelView();
		//Validation  
		String actualHeader = contactPage.validateCancelButton();
		String expectedHeader ="Home";
		System.out.println(actualHeader);
		// Assert that option match exactly
        Assert.assertEquals(actualHeader, expectedHeader, "Actual Header do not match with expected Header.");
	}
	
	@Test
	public void viewSaveAndNew() {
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
		//Click AllTab in home page
		leadsPage.clickAllTab();
		//Click Contact Link
		contactPage.clickContact();
		//Create New contact
		contactPage.clickNewButton();
		//Enter Last Name
		contactPage.enterLastName("LINI");
		//Enter Acc Name
		contactPage.enterAccName(driver);
		//Click Save Button
		contactPage.saveandNewContact();
		//Validation
		String actualContactHeader=contactPage.validateSaveNewContactHeader();
		String expectedContactHeader = "New Contact";
		Assert.assertEquals(actualContactHeader, expectedContactHeader, "Actual name do not match expected name.");
	}
	
}
