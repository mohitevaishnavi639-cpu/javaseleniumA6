package org.automation.ParelelExecution;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Hardik {
	@Test
	public void launchingHardik() {
	WebDriver driver =new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("");
	}
}
