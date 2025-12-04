package com.testng.test;

import java.util.List;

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

public class LeadsTest extends BaseTest{
	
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
		screenShot=new ScreenShot();
		leadsPage =new LeadsPage(driver);
	}
	
	@AfterMethod
	public void afterMethod() {
		//take screenShot
		screenShot.takescreenshot(driver,name);
		//close the application
		closeApplication();
	}
	
	@Test
	public void openLeadPage() {
		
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
		//Click Lead link
		leadsPage.clickLeadLink();
		//Validate lead page
		Boolean pageValidate= leadsPage.validateLeadPage();
		Assert.assertTrue(pageValidate);
	}
	
	@Test
	public void clickLeadDropDown() {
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
		//Click Lead link
		leadsPage.clickLeadLink();
		//Click drop down
		leadsPage.clickLeadViewDropDown();
		//Validate Drop Down
		List<String> actualOptions=leadsPage.validateLeadDropDown();
		//Expected Options
		List<String> expectedOptions = List.of("All Open Leads", "My Unread Leads", "Recently Viewed Leads","Today's Leads","View - Custom 1","View - Custom 2");
		 // Assert that options match exactly
        Assert.assertEquals(actualOptions, expectedOptions, "Dropdown options do not match expected list.");
	}
	
	@Test
	public void leadDropDownGoButton() {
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
		//Click Lead link
		leadsPage.clickLeadLink();
		//Click drop down
		leadsPage.clickLeadViewDropDown();
		//Select 'Todays leads' from Drop Down
		leadsPage.selectLeadOptions();	
		//Click user menu
		userMenuPage.clickUserNavButton();
		//Click logout
		userMenuPage.clickLogout();
		//Enter Email id in Sales Force Login Page
		loginSalesPage.enterLoginEmail("hemamtskec827@agentforce.com"); 
		//Enter Password
		loginSalesPage.enterLoginPassword("hema1234");
		//Click Login Button
		loginSalesPage.clickLoginButton();
		//Click AllTab in home page
		leadsPage.clickAllTab();
		//Click Lead link
		leadsPage.clickLeadLink();
		//Click Go Button
		leadsPage.clickGoButton();
		//Validate Today's Lead View Page
		String actualOption = leadsPage.validateTodaysLead();
		//System.out.println(actualOption);
		String expectedOption ="Today's Leads";
		 // Assert that option match exactly
        Assert.assertEquals(actualOption, expectedOption, "Actual option do not match expected Option.");			
	}
	
	@Test
	public void todaysLeadOption() {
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
		//Click Lead link
		leadsPage.clickLeadLink();
		//Click drop down
		leadsPage.clickLeadViewDropDown();
		//Select 'Todays leads' from Drop Down
		leadsPage.selectLeadOptions();
		//Click Go Button
		leadsPage.clickGoButton();
		//Validate Today's Lead View Page
		String actualOption = leadsPage.validateTodaysLead();
		//System.out.println(actualOption);
		String expectedOption ="Today's Leads";
		 // Assert that option match exactly
        Assert.assertEquals(actualOption, expectedOption, "Actual option do not match expected Option.");
	}
	
	@Test
	public void newLead() {
		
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
		//Click Lead link
		leadsPage.clickLeadLink();
		//Select New Button
		leadsPage.clickNewButton();
		//Enter Last Name
		leadsPage.enterLastName("ABCD");
		//Enter Company Name
		leadsPage.enterCompanyName("ABCD");
		//Click Save
		leadsPage.clickSavePage();
		//Validate new lead page
		String actualLeadName=leadsPage.validateNewLeadName();
		String expectedLeadName="ABCD";
		Assert.assertEquals(actualLeadName, expectedLeadName, "Actual name do not match expected name.");
	}
	
	

}
