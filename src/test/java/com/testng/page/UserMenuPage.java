package com.testng.page;

import java.util.List;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

import com.testng.base.BasePage;

public class UserMenuPage extends BasePage{
	
	WebDriver driver;

	public UserMenuPage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(id="logo")
	WebElement salesforceLogo;
	
	@FindBy(id="userNavButton")
	WebElement userButton;
	
	@FindBy(xpath="//a[text()='Logout']")
	WebElement logoutOption;
	
	@FindBy(xpath="//a[@title='My Profile']")
	WebElement myProfile;
	
	@FindBy(xpath="//a[@title='My Settings']")
	WebElement mysettings;
	
	@FindBy(xpath="//a[@title='Developer Console (New Window)']")
	WebElement devConsole;
	
	
	@FindBy(xpath="//a[@title='Switch to Lightning Experience']")
	WebElement lightningExp;
	
		
	@FindBy(xpath="//a[text()='Home']")
	WebElement homeTab;
	
	@FindBy(xpath="//a[contains(text(),'Developer Console')]")
	WebElement developerConsole;
	
	@FindBy(xpath="//h1[@class='currentStatusUserName']")
	WebElement userName;
  
	@FindBy(id="tailBreadcrumbNode")
	WebElement userNameHeader;
	
	@FindBy(xpath="//a[@class='contactInfoLaunch editLink']")
	WebElement editIcon;
	
	@FindBy(id="aboutTab")
	WebElement aboutTab;
	
	@FindBy(id="lastName")
	WebElement lastName;
	
	@FindBy(xpath="//input[@value='Save All']")
	WebElement saveAllLastName;
		
	@FindBy(name="customize")
	WebElement customizeTab;
	
	@FindBy(id="duel_select_1")
	WebElement tabSelect;
	
	@FindBy(xpath="//img[@title='Remove']")
	WebElement removeField;

	
	@FindBy(name="save")
	WebElement saveTab;
	
	
	@FindBy(xpath="//span[@class='pageDescription']//a")
	WebElement currentDate;
	
	@FindBy(xpath="//a[contains(text(),'8:00 PM')]")
	WebElement time8PM;
	
	@FindBy(xpath="//img[@class='comboboxIcon']")
	WebElement comboBox;
	
	@FindBy(xpath="//li[@class='listItem4']//a")
	WebElement otherOption;
	
	@FindBy(xpath="//a[@title='Busy - Other']")
	WebElement validateEvent;
	
	@FindBy(id="EndDateTime_time")
	WebElement time9PM;

	@FindBy(id="timePickerItem_42")
	WebElement selectTime;

	public void clickUserNavButton() {
		
		// Apply wait and perform click on element
		waitforWebElement(userButton);
		userButton.click();
		
	}
	
	public boolean validateUserMenu() {
		waitforWebElement(userButton);
		boolean userMenuDisplayed = userButton.isDisplayed();
		return userMenuDisplayed;
	}
	
	public boolean userMenuOptions(){
		if(lightningExp.isDisplayed()&&devConsole.isDisplayed()&&mysettings.isDisplayed()&&myProfile.isDisplayed()&&logoutOption.isDisplayed()){
			return true;
		}
		else {
			return false;
		}
		
	}
	
	public void clickLogout() {
			
			// Apply wait and perform click on element
			waitforWebElement(logoutOption);
			logoutOption.click();
		
	}

	public boolean validateLoginPage() {
		// TODO Auto-generated method stub
		waitforWebElement(salesforceLogo);
		boolean logo=salesforceLogo.isDisplayed();
		return logo;
		
		
	}

	public void selectDevConsole() {

      //Click Developer Console
        waitforWebElement(developerConsole);
        developerConsole.click();  
	}
	
	public String validateDevConsole(WebDriver driver) {
		
		// Store the parent window handle
        String parentWindow = driver.getWindowHandle();
        String url=null;
        
        Set<String> allWindows = driver.getWindowHandles();
        // Iterate through the handles
        for (String windowHandle : allWindows) {
            if (!windowHandle.equals(parentWindow)) {
                // Switch to the child window
                driver.switchTo().window(windowHandle);
                url = driver.getCurrentUrl();
                // Close the child window
                //driver.close();
            }
        }
		return url;
	}

	public void clickHomeTab() {
		// Click Home Tab
		waitforWebElement(homeTab);
		homeTab.click();
	}

	public void clickUserName() {
		// Click User Name
		waitforWebElement(userName);
		userName.click();
	}

	public String validateUserPage() {
		// Validation of User Page
		waitforWebElement(userNameHeader);
		String actualUserHeader=userNameHeader.getText();
		return actualUserHeader;
		
	}

	public void clickEditIcon() {
		//Click Edit Icon
		waitforWebElement(editIcon);
		editIcon.click();

	}

	public void clickAboutTab(WebDriver driver) {
		driver.switchTo().frame("contactInfoContentId");
		//Click About tab
		waitforWebElement(aboutTab);
		aboutTab.click();
		
	}

	public void updateLastName() {
		
		//Enter lastName
		waitforWebElement(lastName);
		lastName.clear();
		lastName.sendKeys("Abcd");
	}

	public void clickSaveAll(WebDriver driver) {
		
	
		//Click Save all button
		waitforWebElement(saveAllLastName);
		saveAllLastName.click();
		driver.switchTo().defaultContent();
	}

	public void clickCustomizeMyTab() {
		
		
		waitforWebElement(customizeTab);
		customizeTab.click();
		
	}

	public void selectOptionToRemove() {
		
		//Select Tab 
		waitforWebElement(tabSelect);
		Select select1=new Select(tabSelect);
		select1.selectByVisibleText("Chatter");
		
	}

	public void clickRemoveButton() {
		//Remove Tab
		
		waitforWebElement(removeField);
		removeField.click();
	}

	public void clickSaveButton() {
		//Click Save
		
		waitforWebElement(saveTab);
		saveTab.click();
		
	}

	public boolean validateCustomizeTab() {
		//Click customize tab
		waitforWebElement(customizeTab);
		customizeTab.click();
		
		waitforWebElement(tabSelect);
		Select select=new Select(tabSelect);
				
		// Get all options
        List<WebElement> options = select.getOptions();

        // Value to check
        String valueToCheck = "Chatter";

        boolean found = false;
        for (WebElement option : options) {
            if (option.getText().trim().equalsIgnoreCase(valueToCheck.trim())) {
                found = true;
                break;
            }
            }
        	
        if(found){

        	System.out.println("Value not removed");
        	return false;
        }
        else {

        	System.out.println("Value removed successfully");
        	return true;
        }
        
        
      }

	public void clickCurrentDate() {
		waitforWebElement(currentDate);
		//Click current date  
		currentDate.click();
	}
	
	public void click8PM() {
		waitforWebElement(time8PM);
		//Click the time   
		time8PM.click();
	}
	

	public void clickOtherOption(WebDriver driver) {
		
			//Select Other from Combo Box
			// Store the parent window handle
	        String parentWindow = driver.getWindowHandle();
			
	        waitforWebElement(comboBox);
			comboBox.click();
		
			Set<String> allWindows = driver.getWindowHandles();

		        // Iterate through the handles
		        for (String windowHandle : allWindows) {
		            if (!windowHandle.equals(parentWindow)) {
		                // Switch to the child window
		                driver.switchTo().window(windowHandle);
		               	                

		                // Choose the other option
		                waitforWebElement(otherOption);
		                otherOption.click();
		                
		                try {
		        			Thread.sleep(3000);
		        		} catch (InterruptedException e) {
		        			
		        			e.printStackTrace();
		        		}
		                
		            }
		        }
		        
		        
		        // Switch back to the parent window
		        driver.switchTo().window(parentWindow);
	}

	public void clickEndTime() {
		
		waitforWebElement(time9PM);
		//Select End Time
        time9PM.click();
        
	}

	public void select9PM() {
		waitforWebElement(selectTime);
	    selectTime.click();
		
	}

	public boolean validateCalendarEvent() {
		// TODO Auto-generated method stub
		waitforWebElement(validateEvent);
		boolean event=validateEvent.isDisplayed();
		return event;
		
	}

	

	
	
	

}
