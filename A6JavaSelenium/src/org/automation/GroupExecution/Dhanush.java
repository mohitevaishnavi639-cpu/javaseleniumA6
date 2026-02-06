package org.automation.GroupExecution;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Dhanush {
	@Test(group=south)
	public void launchingDhanush() {
	WebDriver driver =new ChromeDriver();
	driver.manage().window().maximize();   
	driver.get("https://en.wikipedia.org/wiki/Dhanush");
	}
}
