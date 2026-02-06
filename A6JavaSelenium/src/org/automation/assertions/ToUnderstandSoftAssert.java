package org.automation.assertions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.asserts.SoftAssert;

public class ToUnderstandSoftAssert {
	WebDriver driver = new ChromeDriver();
     driver.manage().window().maximize();
     driver.manage().timeouts().implicitlywait(Duration.ofSeconds(10));
     driver.get("https://demowebshop.tricentis.com/");

     String expectedWelcomepageTitle="Demo Web Shop";
     String expectedLoginpageTitle="Demo Web Shop.Login";
     
     SoftAssert sa=new SoftAssert();
     sa.assertEquals(driver.getTitle(),expectedWelcomepageTitle,"Welcome page is not displayed !!");
     
     driver.findElement(By.linkText("log in")).click();
     Thread.sleep(500);
     
     sa.assertEquals(driver.getTitle(),expectedLoginPageTitle,"Login page is not displayed !!");
     
     driver.findElement(By.id("Email")).sendKeys("Vaishnavirm567@gmail.com");
     Thread.sleep(500);
     driver.findElement(By.id("Password")).sendKeys("Vaishnavi@123");
     Thread.sleep(500);
     driver.findElement(By.xpath("//input[@value='log in')).click();"
     Thread.sleep(1000);
     sa.assertAll();
     driver.quit();
}
}
