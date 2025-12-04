package com.testng.test;

import org.openqa.selenium.WebDriver;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.testng.base.BaseTest;
import com.testng.page.AccountPage;
import com.testng.page.LoginSalesPage;
import com.testng.page.UserMenuPage;
import com.testng.utilities.ScreenShot;

public class AccountTest extends BaseTest{
	
	WebDriver driver;
	LoginSalesPage loginSalesPage;
	ScreenShot screenShot;
	UserMenuPage userMenuPage;
	AccountPage accountPage;
	String name;
	
	@BeforeMethod
	public void beforeMethod(){
		//launch the application
		driver = launchApplication();
		loginSalesPage =  new LoginSalesPage(driver);
		userMenuPage =  new UserMenuPage(driver);
		screenShot=new ScreenShot();
		accountPage= new AccountPage(driver);
	}
	
	@AfterMethod
	public void afterMethod() {
		//take screenShot
		screenShot.takescreenshot(driver,name);
		//close the application
		closeApplication();
	}
	
	@Test
	public void createAccount() {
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
		//Click account tab
		accountPage.clickAccountTab();
		//Click New Button
		accountPage.clickNewButton();
		//Enter Account Name
		accountPage.enterAccName("QA Test");
		//Select Type
		accountPage.selectTypeDD();
		//Select Priority
		accountPage.selectPriority();
		// Click Save
		accountPage.clickSaveButton();
		//Validation
		String actualAccName = accountPage.verifyNewAcc();
		String expectedAccName="QA Test";
		// Assert that account name match exactly
        Assert.assertEquals(actualAccName, expectedAccName, "Actual name do not match with expected name.");
	}
	
	@Test
	public void createNewViewAcc() {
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
		//Click account tab
		accountPage.clickAccountTab();
		//Click create new view
		accountPage.clickNewView();
		//Enter view name
		accountPage.enterViewName("HHLN Tech US Corp");
		//Enter Unique Name
		accountPage.enterUniqueName("HHLN_Tech");
		//Click Save Button
		accountPage.clickSaveButton();
		//Validation
		accountPage.verifyNewView();
	}
	
	@Test
	public void editView() {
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
		//Click account tab
		accountPage.clickAccountTab();
		//Select the view name
		accountPage.selectViewDD("");
		//Click edit button
		accountPage.clickEditLink();
		//Enter new view name
		accountPage.enterNewView("");
		//Enter field value
		accountPage.enterFieldValue("");
		//Enter Operator
		accountPage.enterOperator("");
		//Enter Value
		accountPage.enterValue("");
		//Add last activity option from available field to Selected Field
		accountPage.addLastActivity("");
		//Add field
		accountPage.addField();
		//Save
		accountPage.clickSaveButton();
		//validation
		accountPage.verifyViewUpdate();
		
	}
	
	
}
