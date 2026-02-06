import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ValidatingTheEmailEnteredInFBLogin {
	public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.facebook.com/");
	String email = "vaishu@gmail.com";
	WebElement emailTextBox = driver.switchTo().activeElement();
	emailText.clear();
	//fetching class attribute value
	System.out.println(emailTextBox.getAttribute()); 
	emailTextBox.sendKeys(email);
	//fetching value attribute's value for validation
	String enteredemail = emailTextBox.getAttribute();
	if(email.equals(enteredemail))
		 System.out.println("email has been successfully entered");
	else
		System.err.println("email has not been entered");
	}

}
