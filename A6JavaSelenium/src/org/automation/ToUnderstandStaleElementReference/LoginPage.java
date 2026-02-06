package org.automation.ToUnderstandStaleElementReference;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	//Declaration
		@FindBy(id="Email")private WebElement LoginEmailTB;
		@FindBy(id="Password")private WebElement PasswordTB;
		@FindBy(id="RememberMe")private WebElement RememberMeCheckBox;
		@FindBy(id="Forgot-Password")private WebElement ForgotPasswordLink;
		@FindBy(xpath="//input[@value='Log in']")private WebElement LoginButton;
		
		//Initialization
		public LoginPage(WebDriver driver)
		{
			PageFactory.initElements(driver, this);
		}
   
		//Utilization
		public WebElement getLoginEmailTB() {
			return LoginEmailTB;
		}

		public WebElement getPasswordTB() {
			return PasswordTB;
		}

		public WebElement getRememberMeCheckBox() {
			return RememberMeCheckBox;
		}

		public WebElement getForgotPasswordLink() {
			return ForgotPasswordLink;
		}

		public WebElement getLoginButton() {
			return LoginButton;
		}
		
}
