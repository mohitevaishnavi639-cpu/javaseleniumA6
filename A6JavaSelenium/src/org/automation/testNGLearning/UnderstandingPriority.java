package org.automation.testNGLearning;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import org.openqa.selenium.WebDriver;
public class UnderstandingPriority 
{
	@Test(priority = 4,enabled=true)
	public void launchingKalkifashion() {
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://in.kalkifashion.com/");
	}
		@Test(priority = -1,enabled=false)
		public void launchingPurple()
		{
			WebDriver driver =new ChromeDriver();
			driver.manage().window().maximize();
			driver.get("https://www.purplle.com/");
		}
		
		@Test(dependsOnMethods = {"launchingPurple","launchingKalkiFashion"})
		public void launchingFullyFilmy()
		{
			WebDriver driver=new ChromeDriver();
			driver.manage().window().maximize();
			driver.get("https://fullyfilmy.in/");
		}
		
	}


