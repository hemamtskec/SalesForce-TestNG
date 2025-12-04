package com.testng.page;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

import com.testng.base.BasePage;

public class opportunityPage extends BasePage{
	
	WebDriver driver;

	public opportunityPage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(xpath="//img[@title='Opportunities']")
	WebElement oppLink;
	
	@FindBy(xpath="//a[contains(text(),'Opportunity Pipeline')]")
	WebElement pipeLink;
	
	@FindBy(xpath="//h1[@class='noSecondHeader pageType']")
	WebElement pipeLinkHeader;
	
	@FindBy(xpath="//a[contains(text(),'Stuck Opportunities')]")
	WebElement stuckOppLink;
	
	@FindBy(xpath="//h1[@class='noSecondHeader pageType']")
	WebElement stuckLinkHeader;
	
	@FindBy(id="quarter_q")
	WebElement intervalDD;
	
	@FindBy(id="open")
	WebElement includeDD;
	
	@FindBy(xpath="//input[@title='Run Report']")
	WebElement runReport;
	
	@FindBy(xpath="//h1[@class='noSecondHeader pageType']")
	WebElement summaryReportHeader;
	
	@FindBy(id="fcf")
	WebElement oppDD;
	
	@FindBy(name="new")
	WebElement newButton;
	
	@FindBy(id="opp3")
	WebElement oppName;
		
	@FindBy(id="opp4_lkwgt")
	WebElement accNameLookUp;
	
	@FindBy(xpath="//a[contains(text(),'Selenium T')]")
	WebElement accNameTable;
	
	@FindBy(id="opp6")
	WebElement leadSourceDD;
	
	@FindBy(id="opp11")
	WebElement stageDD;
	
	@FindBy(id="opp12")
	WebElement probability;
	
	@FindBy(xpath="//a[text()='User Conference - Jun 17-19, 2002']")
	WebElement source;
	
	@FindBy(id="opp17_lkwgt")
	WebElement primarySource;
	
	
	@FindBy(xpath="//span[@class='dateFormat']//a")
	WebElement closeDate;
	
	@FindBy(name="save")
	WebElement save;  
	
	@FindBy(xpath="//h2[@class='pageDescription']")
	WebElement newOpportunity;
	    
  
	public void clickOppLink() {
		//Click Opportunity Link
		waitforWebElement(oppLink);
		oppLink.click();
		
	}


	public void clickOppPipelineLink() {
		// Click Opportunity PipeLine Link
		waitforWebElement(pipeLink);
		pipeLink.click();
		
	}
	

	public String validateOppPipeline() {
		
		// Validate Opportunity PipeLine Link 
		waitforWebElement(pipeLinkHeader);
		String pipeHeader=pipeLinkHeader.getText();
		return pipeHeader;
	}


	public void clickOppStuckLink() {
		// Click Stuck Opportunity Link
		waitforWebElement(stuckOppLink);
		stuckOppLink.click();
	}


	public String validatestuckOppLink() {
		// Validate Stuck Opportunity Link
		waitforWebElement(stuckLinkHeader);
		String stuckHeader=stuckLinkHeader.getText();
		return stuckHeader;
	}
	
	public void clickIntervalDD() {
		// Click Interval Drop Down
		waitforWebElement(intervalDD);
		intervalDD.click();
		Select selectInterval= new Select(intervalDD);
		selectInterval.selectByIndex(1);
	}
	
	public void clickIncludeDD() {
		// Click Include Drop Down
		waitforWebElement(includeDD);
		includeDD.click();
		Select selectInclude= new Select(includeDD);
		selectInclude.selectByIndex(3);
	}
	
	
	public void clickRunReport() {
		//Click Run Report
		waitforWebElement(runReport);
		runReport.click();
	}
	
	public String validateQuaterlyReport() {
		// Validate Stuck Opportunity Link
		waitforWebElement(summaryReportHeader);
		String reportHeader=summaryReportHeader.getText();
		return reportHeader;
	}


	public void clickOppDD() {
		//Click Opportunity Drop Down
		waitforWebElement(oppDD);
		oppDD.click();
	}
	
	public List<String> validateOppDD(){
		waitforWebElement(oppDD);
		Select dropDown=new Select(oppDD);
		 // Get actual options from drop down
        List<String> actualOptions = new ArrayList<>();
        for (WebElement option : dropDown.getOptions()) {
            actualOptions.add(option.getText().trim());
        }
        
        return actualOptions;
	}


	public void clickNewButton() {
		// Click New Button
		waitforWebElement(newButton);
		newButton.click();
	}
	
	public void enterOppName(String newOppName) {
		waitforWebElement(oppName);
		oppName.sendKeys(newOppName);
	}
	
	public void enterAccountName(WebDriver driver) {
		//Enter Acc Name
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
	                
	                //Select Account Name
	                waitforWebElement(accNameTable);
	                accNameTable.click();
	                
	            	}
			
	        	}
        // Switch back to the parent window
        driver.switchTo().window(parentWindow);
		}


	public void selectLeadSource() {
		// Select Lead Source
	
		waitforWebElement(leadSourceDD);
        leadSourceDD.click();
        
        Select selectLead= new Select(leadSourceDD);
        selectLead.selectByValue("Web");
	}
	
    
    public void selectStage() {
    	waitforWebElement(stageDD);
    	stageDD.click();
    	
        Select selectStage= new Select(stageDD);
        selectStage.selectByValue("Needs Analysis");
        
    }
        
    public void enterProbability() {
    	//Enter probability
    	waitforWebElement(probability);
		probability.click();
		probability.clear();
		probability.sendKeys("20");
    }
    
    
    public void selectPrimarySource(WebDriver driver) {
    	
    	waitforWebElement(primarySource);
    	primarySource.click();
    	
    	String parentWindow = driver.getWindowHandle();
    	Set<String> allnewWindows = driver.getWindowHandles();

        // Iterate through the handles
		        for (String windowHandle : allnewWindows) {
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
		
		                // Choose the option
		                waitforWebElement(source);
		                source.click();
		            }
		        }
        
        // Switch back to the parent window
        driver.switchTo().window(parentWindow);
    }
    
    
    public void enterCloseDate() {
    	
    	waitforWebElement(closeDate);
    	closeDate.click();	
    }
    
    public void clickSave() {
    	
    	waitforWebElement(save);
    	save.click();
    }
    
    
    public String validateNewOpp() {
    	
    	waitforWebElement(newOpportunity);
		String newOppHeader=newOpportunity.getText();
		return newOppHeader;
    	
    }
   
	
	

}
