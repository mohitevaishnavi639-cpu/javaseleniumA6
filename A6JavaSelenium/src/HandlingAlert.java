import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class HandlingAlert {
	public static void main(String[] args) {
		WebDriver driver = ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().getImplicitWaitTimeout();
		driver.get("https://www.w3schools.com/js/tryit.asp?filename=tryjs_prompt");
		Actions action = new Actions(driver);
	   WebElement button = driver.findElement(By.xpath();
		actions.scrollToElement(button).scrollByAmount(0, 200).perform();
		button.click();
		explicitWait.until(ExpectedConditions.alertIsPresent());
		Alert alert = driver.switchTo().alert();
		System.out.println("Alert Message:"+alert.getText());
		alert.accept();
	}

}


