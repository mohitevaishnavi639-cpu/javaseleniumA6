import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class UsingDeselectionMethods {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("http://omayo.blogspot.com/");
		WebElement yearDropDown = driver.findElement(By.id("year"));
		
		Select select = new Select(yearDropDown);
		if(select.isMultiple())
			System.out.println("It is a multi select dropdown");
		else
			System.out.println("It is a single select dropdown");
		List<WebElement>allOptions = select.getOptions();
		
		for(WebElement option : allOptions)
		{
			String text = option.getText();
			select.deselectByIndex(text);
		}
		Thread.sleep(2000);
		//deselect an option based on index
		select.deselectByIndex(1);
		Thread.sleep(2000);
		//deselect an option based on Visible Text
		select.deselectByVisibleText("Audi");
		Thread.sleep(2000);
		//deselect an option based on Value
		select.deselectByValue("volvox");
		Thread.sleep(2000);
		//deselecting all the options
		select.deselectAll();
		
	}

}
