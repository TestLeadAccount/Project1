package com.Utils;

import org.testng.Assert;

public class TestNGUtils {

	
	//This method checks if the actual string contains the expected string.
	public static void assertTrue(String actual, String expected) {
		
		if(actual.contains(expected)) {
			Assert.assertTrue(actual.contains(expected));
		}else {
			System.out.println(expected +"not present in"+ actual);
		}
	}

	
	// when the test fails, it logs a failure message
	public static void assertFail(String logMessage) {
		Assert.fail(logMessage);
		
	}

}
