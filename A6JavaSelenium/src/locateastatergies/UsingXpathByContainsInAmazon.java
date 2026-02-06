package locateastatergies;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingXpathByContainsInAmazon {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in/");
		driver.findElement(By.xpath("//title[text()='Amazon Fashion Store – Shop Clothing, Footwear & Accessories Online at Best Prices - Amazon.in']")).click();
		driver.findElement(By.id()).sendKeys();
		driver.findElement(By.id()).click();
		driver.findElement(By.xpath()).click();
	}

}
