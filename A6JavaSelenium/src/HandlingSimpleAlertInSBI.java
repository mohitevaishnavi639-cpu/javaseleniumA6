import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class HandlingSimpleAlertInSBI {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("");
		
		Actions actions = new Actions(driver);
		actions.contextClick().perform();
		
		Alert alert = driver.switchTo().alert();
		
		alert.accept();
		//alert.dismiss();
		driver.findElement(By.partialLinkText("")).click();
	}

}
 