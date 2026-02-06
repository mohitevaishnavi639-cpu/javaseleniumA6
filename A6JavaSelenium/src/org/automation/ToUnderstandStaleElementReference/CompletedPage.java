package org.automation.ToUnderstandStaleElementReference;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CompletedPage {
	
	@FindBy(xpath ="//strong[text()='Your order has been successfully processed!']")
     private WebElement orderPlacedMsg;
}
