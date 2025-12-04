package com.testng.utilities;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class ScreenShot {
String name;
	
	public void takescreenshot(WebDriver driver, String name) {
		this.name = name;
		Date currentDate = new Date();
		String timestamp = new SimpleDateFormat("yyyy-MM-dd HH-mm-ss").format(currentDate);
		TakesScreenshot screenShot = ((TakesScreenshot)driver);
		File srcFile=screenShot.getScreenshotAs(OutputType.FILE);
		String filePath="C:\\Workspace\\TestNGSalesForce\\screenshots\\automationscreenshot"+name+timestamp+".png";
		File desFile= new File(filePath);
		try {
			FileUtils.copyFile(srcFile, desFile);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
}
