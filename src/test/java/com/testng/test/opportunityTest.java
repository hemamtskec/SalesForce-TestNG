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
import com.testng.page.opportunityPage;
import com.testng.utilities.ScreenShot;

public class opportunityTest extends BaseTest {

	WebDriver driver;
	LoginSalesPage loginSalesPage;
	ScreenShot screenShot;
	UserMenuPage userMenuPage;
	LeadsPage leadsPage;
	opportunityPage oppPage;
	String name;
	
	@BeforeMethod
	public void beforeMethod(){
		driver = launchApplication();
		loginSalesPage =  new LoginSalesPage(driver);
		userMenuPage =  new UserMenuPage(driver);
		screenShot=new ScreenShot();
		leadsPage =new LeadsPage(driver);
		oppPage = new opportunityPage(driver);
	}
	
	@AfterMethod
	public void afterMethod() {
		//take screenShot
		screenShot.takescreenshot(driver,name);
		//close the application
		closeApplication();
	}
	
	
	@Test
	public void oppPipeLineReport() {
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
		//Click Opportunity Link
		oppPage.clickOppLink();
		// Click Opportunity PipeLine Link
		oppPage.clickOppPipelineLink();
		// Validate Opportunity Pipeline Link
		String actualHeader=oppPage.validateOppPipeline();
		String expectedHeader="Opportunity Pipeline";
		
		// Assert that option match exactly
        Assert.assertEquals(actualHeader, expectedHeader, "Actual header name do not match with expected name.");
	}
	
	@Test
	public void stuckOppLink() {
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
		//Click Opportunity Link
		oppPage.clickOppLink();
		// Click Stuck Opportunity Link
		oppPage.clickOppStuckLink();
		// Validate Stuck Opportunity Link
		String actualHeader=oppPage.validatestuckOppLink();
		String expectedHeader="Stuck Opportunities";
		// Assert that option match exactly
        Assert.assertEquals(actualHeader, expectedHeader, "Actual header name do not match with expected name.");
	}
	
	@Test
	public void quarterlyReport() {
		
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
		//Click Opportunity Link
		oppPage.clickOppLink();
		//Click intervalDD
		oppPage.clickIntervalDD();
		//click includeDD
		oppPage.clickIncludeDD();
		//Run Report
		oppPage.clickRunReport();
		//Validate Report Page
		String actualReportName = oppPage.validateQuaterlyReport();
		String expectedReportName="Opportunity Report";
		// Assert that option match exactly
        Assert.assertEquals(actualReportName, expectedReportName, "Actual header name do not match with expected name.");
		
		
	}
	
	@Test
	public void opprotunityDD() {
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
		//Click Opportunity Link
		oppPage.clickOppLink();
		//Click Opportunity Drop Down and validate options
		oppPage.clickOppDD();
		//Validate Opp Drop Down options
		List<String> actualOptions = oppPage.validateOppDD();
		//Expected Options
		List<String> expectedOptions = List.of("All Opportunities","Closing Next Month","Closing This Month","My Opportunities","New Last Week",
				"New This Week","Opportunity Pipeline","Private","Recently Viewed Opportunities","Won");
		// Assert that options match exactly
        Assert.assertEquals(actualOptions, expectedOptions, "Dropdown options do not match expected list.");	
	}
	
	@Test
	public void oppNewButton() {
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
		//Click Opportunity Link
		oppPage.clickOppLink();
		//Click new button
		oppPage.clickNewButton();
		//Enter Opportunity Name
		oppPage.enterOppName("TeckArch Opp");
		//Enter Account Name
		oppPage.enterAccountName(driver);
		//Select Lead Source
		oppPage.selectLeadSource();
		//Select Stage
		oppPage.selectStage();
		//Enter Probability
		oppPage.enterProbability();
		//Select Primary Source
		oppPage.selectPrimarySource(driver);
		// enter Close Date
		oppPage.enterCloseDate();
		//Click Save
		oppPage.clickSave();
		//Validation
		String actualNewHeader = oppPage.validateNewOpp();
		String expectedNewHeader="TeckArch Opp";
		System.out.println(actualNewHeader);
		// Assert that option match exactly
        Assert.assertEquals(actualNewHeader, expectedNewHeader, "Actual header name do not match with expected name.");
	}
}
