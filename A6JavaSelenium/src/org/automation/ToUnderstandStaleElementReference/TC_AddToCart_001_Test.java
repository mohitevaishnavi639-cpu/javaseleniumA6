package org.automation.ToUnderstandStaleElementReference;

import org.automation.TestNGFramework.BaseTest;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class TC_AddToCart_001_Test extends BaseTest{
  @Test
  public void addToCartMethod()
  {
	 BasePage bp=new BasePage(driver);
	 bp.getElectronicsLink().click();
	 
	 ElectronicsPage ep=new ElectronicsPage(driver);
	 ep.getCellPhonesLink().click();
	 
	 CellPhonesPage cpp=new CellPhonesPage(driver);
	 cpp.getCellPhoneAddToCartButton().click();
	 
	 SoftAssert sa=new SoftAssert();
	 sa.assertEquals(cpp.getProductAddedToCartMsg().isDisplayed(), true,"Product is not added to cart!!");
	 
	 
  }
}
