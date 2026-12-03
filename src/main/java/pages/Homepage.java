package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Homepage {

	WebDriver driver;

	// Objects
	@FindBy(xpath = "//span[text()='My Account']")
	private WebElement myAccountdropMenu;

	@FindBy(linkText = "Login")
	private WebElement loginOption;
	
	@FindBy(linkText = "Register")
	private WebElement registerOption;
	
	@FindBy(xpath = "//input[@name='search']")
	private WebElement searchBoxField;
	
	@FindBy(xpath = "//div[@id='search']/descendant::button")
	private WebElement searchButton;
	


	public Homepage(WebDriver dr) {

		driver = dr;
		PageFactory.initElements(dr, this);
	}

	// Actions

	public void clickOnMyAccount() {

		myAccountdropMenu.click();
	}

	public LoginPage selectLoginOption() {

		loginOption.click();
		return new LoginPage(driver);
		
	}
	
	public LoginPage navigateToLoginPage() {
		myAccountdropMenu.click();
		loginOption.click();
		return new LoginPage(driver);
		
	}
	
	
	public RegisterPage selectRegisterOption() {

		registerOption.click();
		return new RegisterPage(driver);
	}
	
	public void enterProductIntoSearchBoxField(String productText) {
		
		searchBoxField.sendKeys(productText);
	}
	
	public SearchPage clickOnSearchButton() {
		
		searchButton.click();
		return new SearchPage(driver);
	}
	
	public RegisterPage navigateToRegisterPage() {
		
		myAccountdropMenu.click();	
		registerOption.click();
		return new RegisterPage(driver);
		
	}
}
