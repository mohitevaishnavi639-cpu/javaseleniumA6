package org.testng.annotations.Test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;

public class HarleyDavidson {
	@Test
	public void launchingiron883(){
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.bikewale.com/harleydavidson-bikes/iron-883/");
		Reporter.log("Launched iron883",true);
	}

}
