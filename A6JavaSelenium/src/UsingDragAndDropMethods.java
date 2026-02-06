import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class UsingDragAndDropMethods {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///C:/Users/DELL/Downloads/DragDrop%20(1).html");
		WebElement draggable = driver.findElement(By.xpath("//div[text()='Seoul']"));
		WebElement droppable = driver.findElement(By.id(""));
		Actions actions = new Actions(driver);
		actions.dragAndDrop(draggable,droppable);
		
	}

}
