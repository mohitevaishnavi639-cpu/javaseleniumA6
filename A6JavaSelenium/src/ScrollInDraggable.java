import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ScrollInDraggable {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://jqueryui.com/draggable/");
		WebElement target = driver.findElement(By.xpath("//h3['text(=(\"widget-title\")']"));
		Actions actions = new Actions(driver);
		actions.scrollToElement(target).scrollByAmount(0, 250).perform();
		target.click();
}
}