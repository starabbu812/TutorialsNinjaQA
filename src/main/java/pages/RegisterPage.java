package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegisterPage {

	WebDriver driver;

	public RegisterPage(WebDriver dr) {

		driver = dr;
		PageFactory.initElements(driver, this);

	}

	@FindBy(xpath = "//input[@id='input-firstname']")
	private WebElement firstNameField;

	@FindBy(xpath = "//input[@id='input-lastname']")
	private WebElement lastNameField;

	@FindBy(xpath = "//input[@id='input-email']")
	private WebElement emailAddressField;

	@FindBy(xpath = "//input[@id='input-telephone']")
	private WebElement telephoneField;

	@FindBy(xpath = "//input[@id='input-password']")
	private WebElement passwordField;

	@FindBy(xpath = "//input[@id='input-confirm']")
	private WebElement passwordconfirmField;

	@FindBy(xpath = "//input[@name='agree']")
	private WebElement privacyPolicyField;

	@FindBy(xpath = "//input[@type='submit']")
	private WebElement continueButton;

	@FindBy(xpath = "//div[@id='content']/h1")
	private WebElement yesNewsLetterOption;

	@FindBy(xpath = "//div[contains(@class,'alert-dismissible')]")
	private WebElement duplicateEmailAddressWarning;

	@FindBy(xpath = "//div[contains(@class,'alert-dismissible')]")
	private WebElement privacyPolicyWarning;

	@FindBy(xpath = "//input[@id='input-firstname']/following-sibling::div")
	private WebElement firstNameWarning;

	@FindBy(xpath = "//input[@id='input-lastname']/following-sibling::div")
	private WebElement lastNameWarning;

	@FindBy(xpath = "//input[@id='input-email']/following-sibling::div")
	private WebElement emailWarning;

	@FindBy(xpath = "//input[@id='input-telephone']/following-sibling::div")
	private WebElement telephoneWarning;

	@FindBy(xpath = "//input[@id='input-password']/following-sibling::div")
	private WebElement passwordWarning;

	public void enterFirstName(String firstNameText) {

		firstNameField.sendKeys(firstNameText);
	}

	public void enterLastName(String lastNameText) {

		lastNameField.sendKeys(lastNameText);
	}

	public void enterEmailAddress(String emailText) {

		emailAddressField.sendKeys(emailText);
	}

	public void enterTelephoneNumber(String telephoneText) {

		telephoneField.sendKeys(telephoneText);
	}

	public void enterPassword(String passwordText) {

		passwordField.sendKeys(passwordText);
	}

	public void enterConfirmPassword(String passwordText) {

		passwordconfirmField.sendKeys(passwordText);
	}

	public void selectPrivacyPolicy() {

		privacyPolicyField.click();

	}

	public AccountSuccessPage clickOnContinue() {

		continueButton.click();
		return new AccountSuccessPage(driver);

	}

	public void selectYesNewsLetterOption() {

		yesNewsLetterOption.click();

	}

	public String retrieveDuplcateEmailAddressWarning() {

		String duplicateEmailText = duplicateEmailAddressWarning.getText();
		return duplicateEmailText;

	}

	public String retrievePasswordWarning() {

		String passwordWarningText = passwordWarning.getText();
		return passwordWarningText;
	}

	public String retrieveTelephoneWarning() {

		String telephoneWarningText = telephoneWarning.getText();
		return telephoneWarningText;
	}

	public String retrieveEmailWarning() {

		String emailWarningText = emailWarning.getText();
		return emailWarningText;
	}

	public String retrieveLastNameWarning() {

		String lastNameWarningText = lastNameWarning.getText();
		return lastNameWarningText;
	}

	public String retrieveFirstNameWarning() {

		String firstNameWarningText = firstNameWarning.getText();
		return firstNameWarningText;
	}

	public String retrievePrivacyPolicyWarning() {

		String privacyPolicyWarningText = privacyPolicyWarning.getText();
		return privacyPolicyWarningText;

	}

	public AccountSuccessPage registerWithMandatoryFields(String firstNameText, String lastNameText, String emailText,
			String telephoneText, String passwordText) {

		firstNameField.sendKeys(firstNameText);
		lastNameField.sendKeys(lastNameText);
		emailAddressField.sendKeys(emailText);
		telephoneField.sendKeys(telephoneText);
		passwordField.sendKeys(passwordText);
		passwordconfirmField.sendKeys(passwordText);
		privacyPolicyField.click();
		continueButton.click();
		return new AccountSuccessPage(driver);

	}

	public AccountSuccessPage registerWithAllFields(String firstNameText, String lastNameText, String emailText,
			String telephoneText, String passwordText) {

		firstNameField.sendKeys(firstNameText);
		lastNameField.sendKeys(lastNameText);
		emailAddressField.sendKeys(emailText);
		telephoneField.sendKeys(telephoneText);
		passwordField.sendKeys(passwordText);
		passwordconfirmField.sendKeys(passwordText);
		yesNewsLetterOption.click();
		privacyPolicyField.click();
		continueButton.click();
		return new AccountSuccessPage(driver);

	}

}
