import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class OpenTheFile {
 public static void main(String[] args) {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("file:///C:/Users/DELL/Downloads/Assign.html");
    driver.findElement(By.xpath("//button[text()='Click Me']")).click();
	driver.findElement(By.id("div[id='content']")).click();
}
}

