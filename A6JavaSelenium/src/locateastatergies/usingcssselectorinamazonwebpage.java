package locateastatergies;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class usingcssselectorinamazonwebpage {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get();
		driver.get();
		driver.findElement(By.linkText()).click();
		driver.findElement(By.cssSelector()).click;
	}

}
