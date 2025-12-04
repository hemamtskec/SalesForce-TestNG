package com.testng.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.testng.utilities.PropertiesFile;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {
	WebDriver driver;
	PropertiesFile property= new PropertiesFile();
	
	public WebDriver launchApplication() {
		
		if(driver==null) {
			WebDriverManager.chromedriver().setup();
			driver=new ChromeDriver();
			String url=property.getProperty("url");
			driver.get(url);
		}
		
		return driver;
	}
	
	public void closeApplication() {
		driver.close();
		driver=null;
	}
}
