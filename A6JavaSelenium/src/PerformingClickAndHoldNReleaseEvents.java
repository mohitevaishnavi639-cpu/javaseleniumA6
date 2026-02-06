import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class PerformingClickAndHoldNReleaseEvents {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get();
		Actions actions = new Actions(driver);
		WebElement capital = driver.findElement(By.xpath(""));
		WebElement country = driver.findElement(By.xpath(""));
		//actions.clickAndHold(capital).release(country).perform();
		actions.moveToElement(capital).clickAndHold().moveToElement(country).release();

	}

}
