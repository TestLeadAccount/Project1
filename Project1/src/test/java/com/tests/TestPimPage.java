package com.tests;

import org.testng.annotations.Test;

import com.AllPages.LoginPage;
import com.AllPages.PimPage;
import com.Base.BasePage;
import com.Utils.CommonUtils;
import com.Utils.TestNGUtils;

public class TestPimPage extends BasePage {

	// now here i want to access login page and pim page variables methods details so we should create objects of that classes to access from it.
	
	LoginPage loginPage = new LoginPage();
	PimPage pimPage = new PimPage();

	
	@Test(description = "Verify than an employee can be added successfully", enabled=true)
	public void addEmployeeThenVerify() {
		
		//first login to the application using the login page method in LoginPage class
		loginPage.login();
		
		//after login verify the welcome selenium page text
		TestNGUtils.assertTrue(CommonUtils.getElementText(loginPage.getWelcomepage()), "Welcome selenium");    // client <-- actual data = Welcome selenium
		
		
	}
}
