package com.testng.page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

import com.testng.base.BasePage;

public class AccountPage extends BasePage{
	
	WebDriver driver;

	public AccountPage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(xpath="//a[contains(text(),'Accounts')]")
	WebElement accTab;
	
	@FindBy(xpath="//input[@title='New']")
	WebElement newButton;
	
	@FindBy(id="acc2")
	WebElement accName;
	
	@FindBy(id="acc6")
	WebElement typeDropdown;
	
	@FindBy(id="00NgL00001zNIwg")
	WebElement priorityDropdown;
	
	@FindBy(name="save")
	WebElement saveAcc;
	
	@FindBy(xpath="//h2[@class='pageDescription']")
	WebElement accNameHeader;
	

	@FindBy(id="devname")
	WebElement uniqueName;
	
	@FindBy(id="fname")
	WebElement viewName;
	
	@FindBy(xpath="//a[contains(text(),'Create New View')]")
	WebElement newView;
	
	@FindBy(name="fcf")
	WebElement newViewDropDown;

	public void clickAccountTab() {
		// Click Account Tab  
		waitforWebElement(accTab);
		accTab.click();		
	}

	public void clickNewButton() {
		//Click new button 
		waitforWebElement(newButton);
		newButton.click();
	}

	public void enterAccName(String accountName) {
		//enter account name  
		waitforWebElement(accName);
		accName.sendKeys(accountName);
	}

	public void selectTypeDD() {
		//Select Type 
		waitforWebElement(typeDropdown);
		typeDropdown.click();
		
		Select select1= new Select(typeDropdown);
		select1.selectByVisibleText("Technology Partner");
	}

	public void selectPriority() {
		//Select Priority 
		waitforWebElement(priorityDropdown);
		priorityDropdown.click();
		
		Select select2= new Select(priorityDropdown);
		select2.selectByVisibleText("High");
		
	}

	public void clickSaveButton() {
		//Click save button 
		waitforWebElement(saveAcc);
		saveAcc.click();
		
	}
	
	public String verifyNewAcc() {
		
		
		waitforWebElement(accNameHeader);
		String actualAcc=accNameHeader.getText();
		return actualAcc;
		
	}

	public void clickNewView() {
		//Click create new view 
		waitforWebElement(newView);
		newView.click();
		
	}

	public void enterViewName(String newViewName) {
		//Enter New View Name
		waitforWebElement(viewName);
		viewName.sendKeys(newViewName);
		
	}

	public void enterUniqueName(String newUniName) {
		//Enter Unique Name
		waitforWebElement(uniqueName);
		uniqueName.click();
		uniqueName.clear();//Clear the auto fill value
		uniqueName.sendKeys(newUniName);
		
	}

	public String verifyNewView() {
		waitforWebElement(newViewDropDown);
		Select dropDown=new Select(newViewDropDown);
		String currentOption = dropDown.getFirstSelectedOption().getText();
		return currentOption;
		
	}

	public void selectViewDD(String string) {
		// TODO Auto-generated method stub
		
	}

	public void clickEditLink() {
		// TODO Auto-generated method stub
		
	}

	public void enterNewView(String string) {
		// TODO Auto-generated method stub
		
	}

	public void enterFieldValue(String string) {
		// TODO Auto-generated method stub
		
	}

	public void enterOperator(String string) {
		// TODO Auto-generated method stub
		
	}

	public void enterValue(String string) {
		// TODO Auto-generated method stub
		
	}

	public void addLastActivity(String string) {
		// TODO Auto-generated method stub
		
	}

	public void addField() {
		// TODO Auto-generated method stub
		
	}

	public void verifyViewUpdate() {
		// TODO Auto-generated method stub
		
	}
	
	/*//Select view 
	WebElement viewSelect=driver.findElement(By.id("fcf"));
	viewSelect.click();
	
	Select select1=new Select(viewSelect);
	select1.selectByContainsVisibleText("HR Tech US Corp");
	
	
	//Click Edit button  
	
	WebElement editLink=driver.findElement(By.xpath("//a[contains(text(),'Edit')]"));
	editLink.click();
	
	
	
	//Enter New View Name
	WebElement viewName=driver.findElement(By.id("fname"));
	viewName.clear();
	viewName.sendKeys("HR Tech US Corp New");
	
	
	//Enter Field value
	
	WebElement field=driver.findElement(By.id("fcol1"));
	field.click();
	
	Select select2=new Select(field);
	select2.selectByContainsVisibleText("Account Name");
	
	//Enter Operator
	WebElement operator=driver.findElement(By.id("fop1"));
	operator.click();
	Select select3=new Select(operator);
	select3.selectByContainsVisibleText("contains");
	
	//Enter Value
	WebElement value=driver.findElement(By.id("fval1"));
	value.sendKeys("a");
	
	//Add last activity option from available field to Selected Field
	WebElement availableField=driver.findElement(By.id("colselector_select_0"));
	Select select4=new Select(availableField);
	select4.selectByContainsVisibleText("Last Activity");
	
	//add field
	WebElement addField=driver.findElement(By.xpath("//img[@title='Add']"));
	addField.click();
	 * 
	 * 
	 * 
	 */
	
	
	
	
	
	
	
	
	
	

}
