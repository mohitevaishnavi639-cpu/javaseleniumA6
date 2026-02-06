package org.automation.ParelelExecution;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SuryaKumar {
	@Test
	public void launchingSuryaKumar() {
	WebDriver driver =new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://en.wikipedia.org/wiki/Suryakumar_Yadav");
	}
}
