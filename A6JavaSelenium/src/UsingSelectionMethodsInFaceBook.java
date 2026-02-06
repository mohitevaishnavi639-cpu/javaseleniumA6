import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class UsingSelectionMethodsInFaceBook {
	
		WebElement yearDropDown = driver.findElement(By.id("year"));
		
		Select select = new Select(yearDropDown);
		List<WebElement> allOptions = select.getOptions();
		
		for(WebElement option : allOptions)
		{
			String value = option.getAttribute("value");
			select.selectByValue(value);
		}
	}

}
