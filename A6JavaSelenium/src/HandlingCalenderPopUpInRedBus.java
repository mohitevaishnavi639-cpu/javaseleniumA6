import java.time.Duration;
import java.time.LocalDateTime;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriver.Options;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingCalenderPopUpInRedBus {
	public static void main(String[] args) {
		LocalDateTime ldt = LocalDateTime.now();
		int date = ldt.getDayOfMonth().toString(); //ex:DECEMBER
		String monthtemp;
		String month = monthtemp.charAt(0)+monthtemp.substring(1).toLowerCase();
		//Ex:December
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		((Options) driver).timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("");
		driver.findElement(By.id("date-box")).click();
		driver.findElement(By.xpath("//div[text()='"]/../..//span[text()='"+date+"']")).click();
        driver.findElement(By.id("return-box")).click();
		driver.findElement(By.xpath("//div[text()='"));
	}

}
