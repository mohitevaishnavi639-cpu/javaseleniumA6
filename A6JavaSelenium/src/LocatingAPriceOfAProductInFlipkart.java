import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatingAPriceOfAProductInFlipkart {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		driver.findElement(By.name("q")).sendKeys(" best phones under 5000",Keys.ENTER);
		WebElement priceElement = driver.findElement(By.xpath"(//div[contains(text(),'Nokia 225 4G DS Keypad Mobile')))
	}

}
