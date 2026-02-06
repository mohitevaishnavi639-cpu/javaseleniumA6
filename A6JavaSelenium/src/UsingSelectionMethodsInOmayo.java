import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingSelectionMethodsInOmayo {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get();
		WebElement dropDownElement = driver.findElement(By.id());
		
		Select select = new Select(dropDownElement);
		//selecting an option based
		
	}

}
