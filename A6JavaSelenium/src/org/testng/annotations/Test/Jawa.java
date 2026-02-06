package org.testng.annotations.Test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;

public class Jawa {
	@Test
	public void launching42bobber()
	{
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("");
		Reporter.log("Launched 42 bobber",true);
	}
	@Test
	public void launchingPerak()
	{
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("");
		Reporter.log("Launched Perak",true);
	}

}
