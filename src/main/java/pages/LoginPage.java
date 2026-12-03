package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

	WebDriver driver;

	// Objects
	@FindBy(id = "input-email")
	private WebElement emailAddressField;

	@FindBy(id = "input-password")
	private WebElement passwordField;

	@FindBy(xpath = "//input[@value='Login']")
	private WebElement loginButton;
	
	@FindBy(xpath = "//div[normalize-space()='Warning: No match for E-Mail Address and/or Password.']")
	private WebElement emailPasswordNotMatching;
	

	public LoginPage(WebDriver dr) {

		driver = dr;
		PageFactory.initElements(dr, this);
	}

	// Actions
	public void enterEmailAddress(String email) {

		emailAddressField.sendKeys(email);
	}

	public void enterPassword(String password) {

		passwordField.sendKeys(password);
	}

	public AccountPage clickOnLoginButton() {

		loginButton.click();
		return new AccountPage(driver);
	}
	
	public String retrievEmailPasswordNotMatchingWaringMessageText() {
		
		String warningText=  emailPasswordNotMatching.getText();
		return warningText;
	}
	
	public AccountPage login(String emailTxt,String passwordTxt) {
		emailAddressField.sendKeys(emailTxt);
		passwordField.sendKeys(passwordTxt);
		loginButton.click();
		return new AccountPage(driver);
	}

}
