package org.testng.annotations.Test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;

public class Suzuki {
	@Test
	public void launchingHayaBusa() {
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.bikewale.com/suzuki-bikes/hayabusa/");
		Reporter.log("Launched HayaBusa",true);
	}
	

}
