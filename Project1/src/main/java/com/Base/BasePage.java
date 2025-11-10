package com.Base;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

import com.Utils.CommonUtils;

public class BasePage {

	WebDriver driver;
	
	@BeforeTest
	public void setUp() throws Exception {
		
		//classname.staticmethodname
		CommonUtils.readPropertiesFile();
		CommonUtils.launchBrowserAndNavigateToApp();
	}
	
	@AfterTest
	public void tearDown() {
		driver.close();
	}
}
