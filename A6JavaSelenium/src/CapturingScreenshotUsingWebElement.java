import java.time.LocalDateTime;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CapturingScreenshotUsingWebElement {
	public static void main(String[] args) 
	{
		LocalDateTime ldt = LocalDateTime.now();
		String timestamp = ldt.toString().replace(':', '-');
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in/");
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("watch");
		//driver.findElement(By.id()).click();
		//WebElement product = driver.findElement(By.xpath());
		
		//step 1:
		//File src = product.getScreenshotAs(Output.Type.File);
		//step 2:
		
	}

}
