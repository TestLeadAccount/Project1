package com.AllPages;

import org.openqa.selenium.By;

import com.Utils.CommonUtils;
import com.Utils.TestNGUtils;

public class LoginPage {

	
		
		 //Web Locators for each web element
		By username = By.xpath("//input[@name='txtUserName']");
		By password = By.xpath("//input[@name='txtPassword']");
		By   clear  = By.xpath("//input[@value='Clear']");
		By   login  = By.xpath("//input[@value='Login']");
		By  welcomepage = By.xpath("//li[text()='Welcome selenium']");
		
		
		//now logging into application by using helping methods or functions
		public void login() 
		{
           try {
        	  CommonUtils.enterValue(getUsername(), "selenium",true);
        	  CommonUtils.enterValue(getPassword(), "selenium",true);
        	  CommonUtils.clickElement(getLogin());
	       // CommonUtils.getElementText(getWelcomepage());
	          
           } catch(Exception e) {
        	   TestNGUtils.assertFail(e.getMessage());
			
   }
		}
           
          //Getters helping functions/methods
		public By getUsername() {
			return username;
		}


		public By getPassword() {
			return password;
		}


		public By getClear() {
			return clear;
		}


		public By getLogin() {
			return login;
		}


		public By getWelcomepage() {
			return welcomepage;
		}

}