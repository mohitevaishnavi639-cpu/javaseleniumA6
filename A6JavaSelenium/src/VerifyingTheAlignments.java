import java.awt.Point;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class VerifyingTheAlignments {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		WebElement emailTextBox = driver.findElement(By.id("email"));
		WebElement passwordTextBox = driver.findElement(By.id("passContainer"));
		
		//fetching the size and location of both elements
		Dimension emailTBSize=emailTextBox.getSize();
		Dimension passTBSize=passwordTextBox.getSize();
		
		Point emailTBLoc=emailTextBox.getLocation();
		Point passTBLocation=passwordTextBox.getLocation();
		
		//verifying left alignment
		if(emailTBLocation.getX() == passwordTBLoc.getX())
			System.out.println("left alignment is proper");
		else
			System.out.println("left alignment is improper");
		
		//verifying right alignment
		if(emailTBLoc.getX()+emailTBSize.getWidth())
			System.out.println("right alignment is proper");
		else
			System.out.println("right alignment is improper");
		
		//verifying overlapping issue
		if(passwordTBLoc.getY() - (emailTBSize.getHeight()>0))
			System.out.println("elements are not overlapped");
		else
			System.out.println("elements are overlapped");
	}

}
