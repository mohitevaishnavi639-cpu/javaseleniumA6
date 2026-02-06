package org.automation.TestNGFramework;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class TC_001_addToCartTest extends BaseTest
{
	@Test
	public void addToCart()
	{
		driver.findElement(By.partialLinkText("ELECTRONICS")).click();
		driver.findElement(By.partialLinkText("Cell phones")).click();
		driver.findElement(By.xpath("//a[text()='Smartphone'])[2]/../../..//input[@value='Add to cart']")).click();
		WebElement productAddMsg=driver.findElement(By.xpath("//p[text()='The product has been added to your']"));
		
	    if(productAddMsg.isDisplayed())
	    {
	    	Reporter.log("product is added to cart !!",true);
	    }
	    else
	    {
	    	Reporter.log("product is not added to cart !!",true);
	    }
	}
	

}
