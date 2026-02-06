import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.v85.dom.model.CharacterDataModified;
import org.openqa.selenium.support.ui.Select;

public class UsingSelectClassMethods {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get();
		WebElement dateDropDown = driver.findElement(By.id("day"));
		Select select = new Select(dateDropDown);
		//verifying date dropdown is a single-select or multi-select 
		if (select.isMultiple());
		   System.out.println("Multi-select dropdown");
		else
			System.out.println("Single-select dropdown");
		//fetching all the options of date dropdown
		List<WebElement>allOptions = select.getOptions();
		//selecting all the options 1 by 1 using selectByIndex() in loop
		for(int index = 0;index <allOptions.size() ;index++)
		{
			Thread.sleep(250);
			select.selectByIndex(index);
		}
		   
	}

}
