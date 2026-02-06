import org.openqa.selenium.WebDriver;

public class closeandquit {
	
	public static void main(String[] args)
	{
		WebDriver driver = new ChromeDriver();
		driver.get();
		driver.switchTo(https://www.amazon.in/)newWindow(WindowType.TAB);
		driver.get();
		driver.SwicthTo(http://flipkart.in/);
		driver.get();
		driver.switchTo(http://nykaa.com/).newWindow(WindowType.WINDOW);
		driver.get();
		Thread.sleep(3000);
		driver.close();
		
	}
}
