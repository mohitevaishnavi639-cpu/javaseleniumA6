package locateastatergies;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class locatingstatergies {
	
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(https://facebook);)
		WebElement emailTextBox=driver.findElement(By.id("email"));
		Thread.sleep(2000);
		WebElement passwordTextBox=driver.findElement(By.id("password"));
		emailTextBox.sendKeys("abc@gmail.com");
		passwordTextBox.sendKeys("abc@123");
		}

}
