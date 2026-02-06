import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class PerformingMouseHOverActionsInDws {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		WebElement electronicsLink = driver.findElement(By.partialLinkText("ELECTRONICS"));
		
		Actions actions = new Actions(driver);
		
		//actions.moveToLocation(330, 200).perform();
		actions.moveToElement(electronicsLink).perform();
		
		actions.moveByOffset(326-427, 201-199).perform();
	}
		
		
}
