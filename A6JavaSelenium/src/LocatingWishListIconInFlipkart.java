import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.w3c.dom.CDATASection;

public class LocatingWishListIconInFlipkart {
	public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.flipkart.com/");
	driver.findElement(By.name("q")).sendKeys("phones",Keys.ENTER);
	driver.findElement(By.xpath("//div['text()svgclass=N1bADFheight=16/../..']")).click();
	}
}
