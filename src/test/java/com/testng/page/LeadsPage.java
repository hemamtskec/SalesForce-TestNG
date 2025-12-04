package com.testng.page;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

import com.testng.base.BasePage;


public class LeadsPage extends BasePage{
	
	WebDriver driver;

	public LeadsPage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(xpath=("//img[@title='All Tabs']"))
	WebElement allTabSign;
	
	@FindBy(xpath="//img[@title='Leads']")
	WebElement leadLink;
	
	@FindBy(xpath="//h1[contains(text(),'Leads')]")
	WebElement leadPage;
	
	@FindBy(id="fcf")
	WebElement leadViewDropDown;
	
	@FindBy(id="00BgL00000KOMwm_listSelect")
	WebElement leadDropDown;
	
	@FindBy(name="go")
	WebElement goButton;
	
	@FindBy(name="new")
	WebElement newButton;
	
	@FindBy(id="name_lastlea2")
	WebElement lastName;
	
	@FindBy(id="lea3")
	WebElement companyName;
	
	@FindBy(name="save")
	WebElement saveButton;
	
	@FindBy(xpath="//h2[@class='pageDescription']")
	WebElement leadName;
	
	
	public void clickAllTab() {
		// Apply wait and perform click on element
		waitforWebElement(allTabSign);
		allTabSign.click();
	}
	
	public void clickLeadLink() {
		// Apply wait and perform click on element
		waitforWebElement(leadLink);
		leadLink.click();
	}
	
	public void clickLeadViewDropDown() {
		// Apply wait and perform click on element
		waitforWebElement(leadViewDropDown);
		leadViewDropDown.click();
	}
	
	
	public boolean validateLeadPage() {
		waitforWebElement(leadPage);
		boolean page=leadPage.isDisplayed();
		return page;
		
	}
	
	public List<String> validateLeadDropDown() {
		waitforWebElement(leadViewDropDown);
		Select dropDown=new Select(leadViewDropDown);
		 // Get actual options from drop down
        List<String> actualOptions = new ArrayList<>();
        for (WebElement option : dropDown.getOptions()) {
            actualOptions.add(option.getText().trim());
        }
        
        return actualOptions;
	}

	public void selectLeadOptions() {
		// TODO Auto-generated method stub
		waitforWebElement(leadViewDropDown);
		Select dropDown=new Select(leadViewDropDown);
		dropDown.selectByVisibleText("Today's Leads");
	}

	public void clickGoButton() {
		// TODO Auto-generated method stub
		// Apply wait and perform click on element
		waitforWebElement(goButton);
		goButton.click();
	}

	public String validateTodaysLead() {
		// TODO Auto-generated method stub
		waitforWebElement(leadDropDown);
		Select dropDown=new Select(leadDropDown);
		String currentOption = dropDown.getFirstSelectedOption().getText();
		return currentOption;
	}

	public void clickNewButton() {
		
		// Apply wait and perform click on element
		waitforWebElement(newButton);
		newButton.click();
	}

	public void enterLastName(String lName) {
		// TODO Auto-generated method stub
		waitforWebElement(lastName);
		lastName.sendKeys(lName);
	}
	
	public void enterCompanyName(String comName) {
		// TODO Auto-generated method stub
		waitforWebElement(companyName);
		companyName.sendKeys(comName);
	}

	public void clickSavePage() {
		// Apply wait and perform click on element
		waitforWebElement(saveButton);
		saveButton.click();
	}
		
	public String validateNewLeadName() {
		waitforWebElement(leadName);
		String nameLead=leadName.getText();
		return nameLead;
		
	
		
		
	}
	
	

}
