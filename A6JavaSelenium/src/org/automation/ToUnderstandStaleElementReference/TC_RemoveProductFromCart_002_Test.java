package org.automation.ToUnderstandStaleElementReference;

import org.automation.TestNGFramework.BaseTest;
import org.testng.Reporter;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class TC_RemoveProductFromCart_002_Test extends BaseTest {
	
	     @Test
          public void removeProductFromCartMethod() throws InterruptedException 
          {
          BasePage bp=new BasePage(driver);
     	 bp.getElectronicsLink().click();
     	 
     	 ElectronicsPage ep=new ElectronicsPage(driver);
     	 ep.getCellPhonesLink().click();
     	 
     	 CellPhonesPage cpp=new CellPhonesPage(driver);
     	 cpp.getCellPhoneAddToCartButton().click();
     	 
     	 SoftAssert sa=new SoftAssert();
     	 sa.assertEquals(cpp.getProductAddedToCartMsg().isDisplayed(), true,"Product is not added to cart !!");
     	 
     	 bp.getShoppingCartLink().click();
     	 
     	 ShoppingCart scp=new ShoppingCart(driver);
     	 scp.removeSmartPhoneMethod();
     	 
     	 try
     	 {
     		 if(scp.getSmartPhoneCartItem().isDisplayed())
     		 {
     	      Reporter.log("Product is not removed from cart",true);
     		 }
         }
     	 catch(Exception e)
     	 {
     		Reporter.log("Product is removed from cart !!",true);
     	 }
       }
    }