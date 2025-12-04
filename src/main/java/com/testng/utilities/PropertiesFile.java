package com.testng.utilities;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class PropertiesFile {
static FileInputStream fileInputstream;
	
	public String getProperty(String key) {
		String filePath="C:\\Workspace\\TestNGSalesForce\\properties\\application.properties";
		
		try {
			fileInputstream= new FileInputStream(filePath);
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		Properties prop = new Properties();
		try {
			prop.load(fileInputstream);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		String value= prop.getProperty(key);
		return value;
	}

}
