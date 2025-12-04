package com.testng.page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;


import com.testng.base.BasePage;

public class LoginSalesPage extends BasePage {
	WebDriver driver;
	
	public LoginSalesPage(WebDriver driver) {
		// TODO Auto-generated constructor stub
		super(driver);
	}
	
	@FindBy(id="username")
	WebElement email;

	@FindBy(id="password")
	WebElement password;
	
	
	@FindBy(id="Login")
	WebElement loginButton;
	
	@FindBy(id="error")
	WebElement errorMsg;
	
	@FindBy(id="save")
	WebElement verify;
	
	@FindBy(id="home_Tab")
	WebElement homeTab;
	
	@FindBy(name="rememberUn")
	WebElement rememberMe;
	
	@FindBy(id="forgot_password_link")
	WebElement forgotPassword;
	
	@FindBy(id="un")
	WebElement userNameEmail;
	
	@FindBy(id="continue")
	WebElement continueButton;
	
	@FindBy(id="header")
	WebElement forgotPwdMsg;
	
	
	public void clickForgotPassword() {
		// Apply wait and perform click on element
		waitforWebElement(forgotPassword);
		forgotPassword.click();
	}
	
	public void enterUserNameEmail(String userEmail) {
		// Apply wait and send email id 
		waitforWebElement(userNameEmail);
		userNameEmail.sendKeys(userEmail);
		
	}
	
	public void clickContinueButton() {
		// Apply wait and perform click on element
		waitforWebElement(continueButton);
		continueButton.click();
	}
	

	public void enterLoginEmail(String userName) {
		// Apply wait and send email id 
		waitforWebElement(email);
		email.sendKeys(userName);
		
	}
	
	public void enterLoginPassword(String passWord) {
		waitforWebElement(password);
		password.sendKeys(passWord);
	}

	public void clickLoginButton() {
		// Apply wait and perform click on element
		waitforWebElement(loginButton);
		loginButton.click();
	}
	
		
	public void verifyLogin() {
		try {
			Thread.sleep(20000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
//		WebDriverWait wait = new WebDriverWait(driver,40);
//		wait.until(ExpectedConditions.elementToBeClickable(verify));
		verify.click();
	}

	
	public String errorMesssage() {
		waitforWebElement(errorMsg);
		String error=errorMsg.getText();
		return error;
	}
		
	public boolean homeTabValidate() {
		// Apply wait 
		waitforWebElement(homeTab);
		boolean resultHome = homeTab.isDisplayed();
		return resultHome;
			}

	public void clickCheckBox() {
		// Apply wait and perform click on element
		waitforWebElement(rememberMe);
		rememberMe.click();	
	}
	
	public String userNameValidate() {
		try {
			Thread.sleep(6000);
		} catch (InterruptedException e) {
			
			e.printStackTrace();
		}
		//waitforWebElement(email);
		String userNameText=email.getAttribute("value");
		return userNameText;
	}

	
	public boolean validateCheckBox() {
		// Apply wait and perform click on element
		try {
			Thread.sleep(6000);
		} catch (InterruptedException e) {
			
			e.printStackTrace();
		}
		//waitforWebElement(rememberMe);
		boolean selectBox = rememberMe.isSelected();
		return selectBox;
	}
	
	public String forgotPwdMesssage() {
		waitforWebElement(forgotPwdMsg);
		String forgotMsg=forgotPwdMsg.getText();
		return forgotMsg;
	}
}
