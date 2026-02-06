package org.automation.ToUnderstandStaleElementReference;

import java.time.Duration;

import org.apache.batik.apps.rasterizer.Main;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToUnderstandStaleElementReferance {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demowebshop.tricentis.com/");
		
		WebElement loginLink=driver.findElement(By.linkText("log in"));
		loginLink.click();
		Thread.sleep(500);
		
		WebElement emailTB=driver.findElement(By.id("Email"));
		emailTB.sendKeys("Vaishnavirm567@gmail.com");
		Thread.sleep(500);
		
		WebElement passwordTB=driver.findElement(By.id("Password"));
		
		//To refresh the web page
		driver.navigate().refresh();
		
		//Because old address is used,we get'StaleElementReferanceException'
		passwordTB.sendKeys("Vaishnavi@123");
		
		WebElement loginButton=driver.findElement(By.xpath("//input[@value='Log in']"));
	}
}