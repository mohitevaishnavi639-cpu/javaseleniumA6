import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class switchingcontroltoanewtaborwindow {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("");
		//to open a new tab
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("");
		//to open a new window
		driver.switchTo().newWindow(WindowType.WINDOW);
		driver.get("");
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("");
	}

}
