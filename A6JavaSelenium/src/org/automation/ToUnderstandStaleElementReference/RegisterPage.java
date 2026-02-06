package org.automation.ToUnderstandStaleElementReference;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegisterPage {
	
	//Declaration
	@FindBy(id="gender-male")private WebElement maleRadioButton;
	@FindBy(id="gender-female")private WebElement femaleRadioButton;
	@FindBy(id="first-name")private WebElement firstnameTB;
	@FindBy(id="last-name")private WebElement lastnameTB;
	@FindBy(id="email")private WebElement emailTB;
	@FindBy(id="password")private WebElement passwordTB;
	@FindBy(id="confirm-password")private WebElement confirmpaswordTB;
	@FindBy(id="register-Button")private WebElement registerButton;
	
	//Initialization
	public RegisterPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	public WebElement getMaleRadioButton() {
		return maleRadioButton;
	}
	public WebElement getFemaleRadioButton() {
		return femaleRadioButton;
	}
	public WebElement getFirstnameTB() {
		return firstnameTB;
	}
	public WebElement getLastnameTB() {
		return lastnameTB;
	}
	public WebElement getEmailTB() {
		return emailTB;
	}
	public WebElement getPasswordTB() {
		return passwordTB;
	}
	public WebElement getConfirmpaswordTB() {
		return confirmpaswordTB;
	}
	public WebElement getRegisterButton() {
		return registerButton;
	}
	
}
