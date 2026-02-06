import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class PerformingDoubleClickActions {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("http://omayo.blogspot.com/");
		WebElement button = driver.findElement(By.xpath());
		Actions actions = new Actions(driver);
		//actions.doubleClick(button).perform();
		actions.moveToElement(button).doubleClick().perform();
	}

}
