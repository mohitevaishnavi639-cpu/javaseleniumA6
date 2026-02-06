import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.WheelInput.ScrollOrigin;

public class ScrollUsingScrollByOrigin {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.naukri.com/");
		WebElement target = driver.findElement(By.xpath(""));
		
		Actions act = new Actions(driver);
		ScrollOrigin scrollOrigin = ScrollOrigin.fromElement(target);
		
		act.scrollfromOrigin(scrollOrigin,0,200).perform();
		
		target.click();
}
}