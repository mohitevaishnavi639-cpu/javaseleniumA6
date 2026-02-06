package org.automation.GroupExecution;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class MaheshBabu {
	@Test(group=south)
	public void launchingMaheshhBabu() {
	WebDriver driver =new ChromeDriver();
	driver.manage().window().maximize();   
	driver.get("https://en.wikipedia.org/wiki/Mahesh_Babu");
	}
}
