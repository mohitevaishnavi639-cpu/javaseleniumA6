package org.automation.ToUnderstandStaleElementReference;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

//Declaration
public class CheckoutPage {
	@FindBy(id="BillingNewAddress_CountryId")private WebElement bilingAddressCountryDD;
	@FindBy(id="billing-address-select")private WebElement billingAddressNewAddressDD;
	@FindBy(id="BillingNewAddress_City")private WebElement cityTB;
	@FindBy(id="BillingNewAddress_Address1")private WebElement Address1TB;
	@FindBy(id="BillingNewAddress_ZipPostalCode")private WebElement pincodeTB;
	@FindBy(id="BillingNewAddress_PhoneNumber")private WebElement phonenumberTB;
	@FindBy(xpath="//input[@onclick='Billing.save()']")
	private WebElement billingAddressContinueButton;
			
			@FindBy(id="shipping-address_select")private WebElement shippingAddressDD;
			
			@FindBy(xpath="//input[@onclick='Shipping.save()']")
					private WebElement shippingAddressContinueButton;
			
			@FindBy(xpath="//input[@onclick='ShippingMethod.save()']")
			private WebElement shippingMethodContinueButton;
			
			@FindBy(xpath="//input[@onclick='PaymentMethod.save()']")
			private WebElement paymentMethodContinueButton;
			
			@FindBy(xpath="//input[@onclick='PaymentInfo.save()']")
			private WebElement paymentInfoContinueButton;
			
			@FindBy(xpath="//input[@onclick='ConfirmOrder.save()']")
			private WebElement ConfirmOrderConfirmButton;
			
			//Initialization
			public CheckoutPage(WebDriver driver)
			{
				PageFactory.initElements(driver, this);
			}

			//Utilization
			public WebElement getBilingAddressCountryDD() {
				return bilingAddressCountryDD;
			}

			public WebElement getCityTB() {
				return cityTB;
			}

			public WebElement getAddress1TB() {
				return Address1TB;
			}

			public WebElement getPincodeTB() {
				return pincodeTB;
			}

			public WebElement getPhonenumberTB() {
				return phonenumberTB;
			}

			public WebElement getBillingAddressContinueButton() {
				return billingAddressContinueButton;
			}

			public WebElement getShippingAddressDD() {
				return shippingAddressDD;
			}

			public WebElement getShippingAddressContinueButton() {
				return shippingAddressContinueButton;
			}

			public WebElement getShippingMethodContinueButton() {
				return shippingMethodContinueButton;
			}

			public WebElement getPaymentMethodContinueButton() {
				return paymentMethodContinueButton;
			}

			public WebElement getPaymentInfoContinueButton() {
				return paymentInfoContinueButton;
			}

			public WebElement getConfirmOrderConfirmButton() {
				return ConfirmOrderConfirmButton;
			}
			
			//Operational Method/Bussiness Logic
			
			public void buyProduct(String city,String pincode,String phoneNo)
			{
				try {
					if(billingAddressNewAddressDD.isDisplayed())
					{
						su.selectByVisibleTextMethod(billingAddressNewAddressDD,"New Address");
					}
				}
				catch(exception e)
				{
					su.selectByVisibleTextMethod(billingAddressCountryDD,"India");
				}
				
				su.selecyByVisibleTextMethod(billingAddressCountryDD,"India");
				cityTB.sendKeys(city);
				address1TB.sendKeys(address1);
				pincodeTB.sendKeys(pinCode);
				phoneNumberTB.sendKeys(phoneNO);
				Thread.sleep(2000);
				billingAddressContinueButton.click();
				shippingAddressContinueButton.click();
				shippingMethodContinueButton.click();
				paymentMethodContinueButton.click();
				paymentInfo
			}
			
			
}
