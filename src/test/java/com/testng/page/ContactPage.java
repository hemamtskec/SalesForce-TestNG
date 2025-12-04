package com.testng.page;

import java.util.Set;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

import com.testng.base.BasePage;

public class ContactPage extends BasePage{

	WebDriver driver;

	public ContactPage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(id="hotlist_mode")
	WebElement recCreated;
	
	@FindBy(xpath="//img[@title='Contacts']")
	WebElement contact;
	
	@FindBy(id="fcf")
	WebElement contactDD;
	
	@FindBy(name="fcf")
	WebElement newContactDD;
	
	@FindBy(xpath="//span[text()='Harry']")
	WebElement contactName;
	
	@FindBy(xpath="//h2[@class='pageDescription']")
	WebElement validateName;
	
	@FindBy(name="new")
	WebElement newContact;
	
	@FindBy(id="name_lastcon2")
	WebElement lName;
	
	@FindBy(id="con4_lkwgt")
	WebElement accNameLookUp;
	
	@FindBy(xpath="//a[contains(text(),'Selenium T')]")
	WebElement accNameTable;
	
	@FindBy(xpath="//input[@name='save']")
	WebElement saveContact;
	
	@FindBy(xpath="//h2[@class='pageDescription']")
	WebElement newContactValidate;
	
	@FindBy(xpath="//a[contains(text(),'Create New View')]")
	WebElement newView;
	
	@FindBy(id="fname")
	WebElement viewName;
	
	@FindBy(id="devname")
	WebElement uniqueName;
	
	@FindBy(name="save")
	WebElement saveViewButton;
	
	@FindBy(name="fcf")
	WebElement actualView;
	
	@FindBy(xpath="//div[contains(text(),'You must enter a value')]")
	WebElement actualError;
	
	@FindBy(name="cancel")
	WebElement cancelViewButton;
		
	@FindBy(xpath="//h2[@class='pageDescription']")
	WebElement contactHeader;
	
	@FindBy(xpath="//input[@name='save_new']")
	WebElement saveAndNewButton;
	
	@FindBy(xpath="//h2[@class='pageDescription']")
	WebElement newContactHeader;
	
	public void clickContact() {
		//Click Contact Link
		waitforWebElement(contact);
		contact.click();
	}

	public void selectRecentContact() {
		// Select Recent Contact
		waitforWebElement(recCreated);
		recCreated.click();
				
		Select selectRecent = new Select(recCreated);
		selectRecent.selectByValue("2");
	}
	
	public String validateRecentContact() {
		
		waitforWebElement(recCreated);
		Select selectRecent = new Select(recCreated);
		String actualOption = selectRecent.getFirstSelectedOption().getText();
		return actualOption;
	}

	public void myContactOption() {
		// TODO Auto-generated method stub
		waitforWebElement(contactDD);
		contactDD.click();
				
		Select selectView= new Select(contactDD);
		selectView.selectByValue("00BgL00000KOMxT");
	}
	
	public String validateMyContact() {
		waitforWebElement(newContactDD);
		Select selectOption = new Select(newContactDD);
		String actualOption = selectOption.getFirstSelectedOption().getText();
		return actualOption;
	}

	public void clickContactName() {
		// TODO Auto-generated method stub
		waitforWebElement(contactName);
		contactName.click();
		
	}
	
	
	public String validateContactName() {
		// Validate Stuck Opportunity Link
		waitforWebElement(validateName);
		String conName=validateName.getText();
		return conName;
	}

	public void clickNewButton() {
			
		//Click new button
		waitforWebElement(newContact);
		newContact.click();
	}

	public void enterLastName(String lastName) {
		// Enter Last Name
		waitforWebElement(lName);
		lName.sendKeys(lastName);
	}

	public void enterAccName(WebDriver driver) {
		// TODO Auto-generated method stub
		
		String parentWindow = driver.getWindowHandle();
		waitforWebElement(accNameLookUp);
		accNameLookUp.click();
		
		Set<String> allWindows = driver.getWindowHandles();

        // Iterate through the handles
        for (String windowHandle : allWindows) {
            if (!windowHandle.equals(parentWindow)) {
                // Switch to the child window
                driver.switchTo().window(windowHandle);
                
                try {
        			Thread.sleep(5000);
        		} catch (InterruptedException e) {
        			// TODO Auto-generated catch block
        			e.printStackTrace();
        		}
                
                driver.switchTo().frame("resultsFrame");
                //Wait for the element
                waitforWebElement(accNameTable);
                // Choose the acc name
                accNameTable.click();
                
                //driver.switchTo().defaultContent();
                
            }
        }
        // Switch back to the parent window
        driver.switchTo().window(parentWindow);
		
	}

	public void saveContact() {
		// Click Save Button
		//Wait for the element
        waitforWebElement(saveContact);
        saveContact.click();
		
	}

	public String validateNewContact() {
		// New Contact Validate
		waitforWebElement(newContactValidate);
		String actualContact=newContactValidate.getText();
		return actualContact;
	}

	public void clickNewView() {
		// Click New View
		waitforWebElement(newView);
		newView.click();
		
	}

	public void enterViewName(String viewNewName) {
		// TODO Auto-generated method stub
		waitforWebElement(viewName);
		viewName.sendKeys(viewNewName);
	}

	public void enterUniqueName(String uniqueViewName) {
		
		//enter view unique name
		waitforWebElement(uniqueName);
		uniqueName.click();
		uniqueName.clear();
		uniqueName.sendKeys(uniqueViewName);
	}

	public void clickSaveNewView() {
		//save the new view
		waitforWebElement(saveViewButton);
		saveViewButton.click();
		
	}

	public String validateNewView() {
		//Validate New View actualView
		waitforWebElement(actualView);
		Select option = new Select(actualView);
		String actualvalue = option.getFirstSelectedOption().getText();
		return actualvalue;
	}
	
		
	public String validateNewViewError() {
		// Validation
		waitforWebElement(actualError);
		String newViewError=actualError.getText();
		return newViewError;	
	}

	public void clickCancelView() {
		// TODO Auto-generated method stub
		waitforWebElement(cancelViewButton);
		cancelViewButton.click();
	}
	
	public String validateCancelButton() {
				
		//Validation
		waitforWebElement(contactHeader);
		String actualvalue = contactHeader.getText();
		return actualvalue;
	}

	public void saveandNewContact() {
		//save and new button
		waitforWebElement(saveAndNewButton);
		saveAndNewButton.click();
		
	}

	public String validateSaveNewContactHeader() {
		waitforWebElement(newContactHeader);
		String actualNewHeader=newContactHeader.getText();
		return actualNewHeader;
	}
	
	
	
	
}
