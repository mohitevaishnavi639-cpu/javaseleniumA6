import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class PerformingDragAndDropActions {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.reliancedigital.in/");
		//driver.findElement(By.xpath("")).click();
		//Thread.sleep(3000);
		//driver.findElement(By.xpath(""))).sendKeys("Mobiles",Keys.ENTER);
		
		//Thread.sleep(5000);
		//WebElement slider = driver.findElement(By.xpath(""));
		//Actions actions = new Actions(driver);
		
		//actions.dragAndDropBy(slider,60,0).perform();
		//Thread.sleep(8000);
		//actions.dragAndDropBy(slider,-30,0).perform();
		
	}

}
