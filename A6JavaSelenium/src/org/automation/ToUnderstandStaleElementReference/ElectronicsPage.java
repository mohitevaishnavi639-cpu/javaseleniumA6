package org.automation.ToUnderstandStaleElementReference;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ElectronicsPage {
      @FindBy(partialLinkText="Cell Phones")private  WebElement cellPhonesLink;
      @FindBy(partialLinkText="Camera ,Photo")private  WebElement cameraPhotoLink;
      
      public ElectronicsPage(WebDriver driver)
      {
    	  PageFactory.initElements(driver, this);
      }

      //Utilization
	  public WebElement getCellPhonesLink() {
		  return cellPhonesLink;
	  }

	  public WebElement getCameraPhotoLink() {
		  return cameraPhotoLink;
	  }
}
