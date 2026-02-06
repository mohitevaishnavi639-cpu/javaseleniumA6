package org.automation.ParelelExecution;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Rohit {
	@Test
	public void launchingRohit() {
	WebDriver driver =new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://en.wikipedia.org/wiki/Rohit_Sharma");
}
}