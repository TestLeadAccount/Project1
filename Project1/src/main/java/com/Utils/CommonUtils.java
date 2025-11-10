package com.Utils;

import java.io.FileInputStream;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class CommonUtils {
	
	public static FileInputStream fis;
	public static Properties config;
	public static WebDriver driver;
	
	
	//this method loads the application's configuration settings from a properties file.
	public static void readPropertiesFile() throws Exception {
		
		try {
		//Access the config.properties file into working environment
		fis = new FileInputStream("C:\\Users\\Durga Prasad Pilla\\eclipse-workspace\\Project1\\src\\test\\resource\\config.properties");
		 //create memory space for that config.properties file
		config = new Properties();
		//Store config.properties file into memory space
		config.load(fis);
		}catch(Exception e) {
			System.out.println(e.getMessage());
		}
		
	}


//The method launches a specified web browser and navigate to a URL
     public static  void launchBrowserAndNavigateToApp() {
    	
    	 try{
    		 
    		 String browserName = config.getProperty("browser");
    	 
    		 if(browserName.equals("Firefox")) {
    		 driver= new FirefoxDriver();
    		 driver.manage().window().maximize();
    	 }else if(browserName.equals("Chrome")) {
    		 driver= new ChromeDriver();
    		 driver.manage().window().maximize();
    	 }else if(browserName.equals("Edge")) {
    		 driver=new EdgeDriver();
    		 driver.manage().window().maximize();
    	 }else {
    		 System.out.println("Unable to launch the browser");
    		 
    	 }driver.get(config.getProperty("Url"));
    		 
     }catch(Exception e) {
    	 System.out.println(e.getMessage());
     }
     }
     
     
     
     //to find or locate an element in a webpage
     public static WebElement findElement(By by)
     {
    	 WebElement element=null;
    	 
    	 try {
    	      element = driver.findElement(by);
    	 }catch(Exception e) {
    		 TestNGUtils.assertFail(e.getMessage());
    	 }
    	 return element;
     }
     
     
     
     //this method is used to clear or delete before input to the textbox or any input field 
     public static void clearWholeText(By by)  {
   
     try {
    	 findElement(by).clear();
     }catch(Exception e) {
		 TestNGUtils.assertFail(e.getMessage());
     }
   }
 
     
   // this method is used to enter the value into the input field
     public static void enterValue(By by, String value, boolean eClear) {
    	 
    	 try {
    		 if(eClear) {
    			 clearWholeText(by);
    		 }
    	 
    		 findElement(by).sendKeys(value);
    		 
    	 }catch(Exception e) {
    		 TestNGUtils.assertFail(e.getMessage());
     }
     }   
     
     //to click on any element
     public static void clickElement(By by) {
    	 try {
    		 findElement(by).click();
    	 }catch(Exception e) {
    		 TestNGUtils.assertFail(e.getMessage());
    	 }
     }
     
     
     //to get any of the element text
     public static  String getElementText(By by) {
    	 
    	 String elementText =null;
    	 
    	 try {
    		elementText = findElement(by).getText();
    	 }catch(Exception e) {
    		 TestNGUtils.assertFail(e.getMessage());
    	 }
    	 return elementText;   //"welcome selenium"
     }
     
     
     
     
     
     
     
  
    	 
    	 
    	 
    	 
    	 
    	 
    	 
    	 
    	 
    	 
    	 
    	 
    	 
    	 
    	 
    	 
    	 
    	 
    	 
}
































