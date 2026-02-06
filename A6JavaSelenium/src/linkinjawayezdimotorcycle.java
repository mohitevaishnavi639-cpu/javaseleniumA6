import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
 public class linkinjawayezdimotorcycle {
	
	public static void main(String[] args)
	{
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("");
		driver.findElement(By.linkText()).click();
		driver.findElement(By.linkText()).click();
	}

}
