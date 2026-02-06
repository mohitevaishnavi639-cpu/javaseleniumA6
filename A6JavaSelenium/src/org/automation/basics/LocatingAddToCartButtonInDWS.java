package org.automation.basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatingAddToCartButtonInDWS {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
	   driver.findElement( By.partialLinkText("APPAREL & SHOES")).click();
	   driver.findElement(By.xpath()).click();
	   Thread.sleep(5000);
	   driver.findElement(By.xpath()).click();
	   }

}
