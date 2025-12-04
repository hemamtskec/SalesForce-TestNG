package com.testng.test;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.testng.base.BaseTest;
import com.testng.page.LeadsPage;
import com.testng.page.LoginSalesPage;
import com.testng.page.UserMenuPage;
import com.testng.utilities.ScreenShot;

public class UserMenuTest extends BaseTest {
	WebDriver driver;
	LoginSalesPage loginSalesPage;
	ScreenShot screenShot;
	UserMenuPage userMenuPage;
	LeadsPage leadsPage; 
	String name;
	

	@BeforeMethod
	public void beforeMethod(){
		driver = launchApplication();
		loginSalesPage =  new LoginSalesPage(driver);
		userMenuPage =  new UserMenuPage(driver);
		leadsPage = new LeadsPage(driver);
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
	public void userMenuDropDown() {
		//login to Salesforce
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
		//Validate user menu dropdown
		boolean validateUser=userMenuPage.validateUserMenu();
		Assert.assertTrue(validateUser);
		//Click User menu
		userMenuPage.clickUserNavButton();
		
		//Validate options in User menu drop down
		boolean validateUserOptions =userMenuPage.userMenuOptions();
		Assert.assertTrue(validateUserOptions);	
	}
	
	@Test
	public void userMenuLogout() {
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
		//Click User menu
		userMenuPage.clickUserNavButton();
		userMenuPage.clickLogout();
		//validate login page 
		boolean salesLogo = userMenuPage.validateLoginPage();
		Assert.assertTrue(salesLogo);
	}
	
	@Test
	public void userMenuDevConsole() {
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
		//Click User menu
		userMenuPage.clickUserNavButton();
		//Select Developer Consoler
		userMenuPage.selectDevConsole();
		//validation
		String actualURL= userMenuPage.validateDevConsole(driver);
		String expectedURL = "https://orgfarm-626df255d9-dev-ed.develop.my.salesforce.com/_ui/common/apex/debug/ApexCSIPage";
		System.out.println(actualURL);
		// Assert that URL match exactly
        Assert.assertEquals(actualURL, expectedURL, "Actual URL do not match with expected URL.");
	}
	
	@Test
	public void verifyFirstLastNameTC33() {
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
		//Click Home Tab
		userMenuPage.clickHomeTab();
		//Click User Name
		userMenuPage.clickUserName();
		//Validate User Name Page
		String actualUserName = userMenuPage.validateUserPage();
		String expectedUserName ="Hemaranjani Abcd ";
		System.out.println(actualUserName);
		// Assert that user name match exactly
        Assert.assertEquals(actualUserName, expectedUserName, "Actual name do not match with expected name.");
	}
	
	@Test
	public void editLastNameTC34() {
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
		//Click Home Tab
		userMenuPage.clickHomeTab();
		//Click User Name
		userMenuPage.clickUserName();
		//Click edit icon
		userMenuPage.clickEditIcon();
		//Click About Tab
		userMenuPage.clickAboutTab(driver);
		//Update Last Name
		userMenuPage.updateLastName();
		//click Save All
		userMenuPage.clickSaveAll(driver);
		//Validation
		String actualName = userMenuPage.validateUserPage();
		String expectedName ="Hemaranjani Abcd ";
		System.out.println(actualName);
		// Assert that user name match exactly
        Assert.assertEquals(actualName, expectedName, "Actual name do not match with expected name.");
	}
	
	@Test
	public void tabCustomizeTC35() {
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
		//Click customize tab
		userMenuPage.clickCustomizeMyTab();
		//Select a option to remove
		userMenuPage.selectOptionToRemove();
		//Click Remove Button
		userMenuPage.clickRemoveButton();
		//Click Save
		userMenuPage.clickSaveButton();
		//Validation
		Boolean tabRemoved= userMenuPage.validateCustomizeTab();
		System.out.println(tabRemoved);
		Assert.assertTrue(tabRemoved);
	}
	
	@Test
	public void blockingEventCalendarTC36() {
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
			//click on home tab
			userMenuPage.clickHomeTab();
			//click on current date
			userMenuPage.clickCurrentDate();
			//Click 8 PM
			userMenuPage.click8PM();
			//Select other from combo box
			userMenuPage.clickOtherOption(driver);
			//Click end time option
			userMenuPage.clickEndTime();
			//Select 9 PM
			userMenuPage.select9PM();
			//save
			userMenuPage.clickSaveButton();
			//Validating the event
			Assert.assertTrue(userMenuPage.validateCalendarEvent());
	}
	
			
			
}
