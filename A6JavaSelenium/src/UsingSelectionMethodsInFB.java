import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingSelectionMethodsInFB {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://facebook.com/reg");
	WebElement monthDropDown =driver.findElement(By.id("month"));
	
	Select select = new Select(monthDropDown);
	
	//fetching all the options of the month dropdown
	List<WebElement> allOptions = select.getOptions();
	
	//selecting all the options 1 by 1 using selectByVisibleText() in loop
	for(WebElement option : allOptions)
	{
		Thread.sleep(500);
		String text = option.getText();
		select.selectByVisibleText(text);
	}
