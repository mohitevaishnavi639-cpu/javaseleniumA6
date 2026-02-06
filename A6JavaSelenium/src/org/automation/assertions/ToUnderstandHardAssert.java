package org.automation.assertions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ToUnderstandHardAssert {
	        @Test
            public void validLogin()
            {
	        	WebDriver driver = new ChromeDriver();
	    		driver.manage().window().maximize();
	    		driver.get("https://demowebshop.tricentis.com/");
	    		
	    		String expectedWelcomepageTitle="Demo Web Shop";
	    		String expectedLoginpageTitle="Demo Web Shop.Login";
	    		
	    		Assert.assertEquals(driver.getTitle(), expectedWelcomepageTitle);
            }
}
