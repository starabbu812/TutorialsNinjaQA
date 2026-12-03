package testcases;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.Base;
import pages.AccountPage;
import pages.AccountSuccessPage;
import pages.Homepage;
import pages.RegisterPage;
import utils.UtilitiesClass;

public class RegisterTest extends Base {

	Homepage homepage;
	RegisterPage registerPage;
	AccountSuccessPage accountSuccessPage;

	public RegisterTest() {
		super();
	}

	public WebDriver driver;

	@BeforeMethod
	public void setUp() {

		driver = initializeBrowserAndOpenApplicationURL(properties.getProperty("browserName"));
		homepage = new Homepage(driver);
		registerPage = homepage.navigateToRegisterPage();
		
		/*
		 * homepage.clickOnMyAccount(); registerPage = homepage.selectRegisterOption();
		 */

	}

	@AfterMethod
	public void tearDown() {
		driver.quit();
	}

	@Test(priority = 1)
	public void verifyRegisteringAnAccountWithMandatoryFields() {

		// registerPage = new RegisterPage(driver);
		registerPage.enterFirstName(UtilitiesClass.randomString().toUpperCase());
		registerPage.enterLastName(UtilitiesClass.randomString().toUpperCase());
		registerPage.enterEmailAddress(UtilitiesClass.randomString() + "@gmail.com");
		registerPage.enterTelephoneNumber(UtilitiesClass.randomNumber());
		String password = UtilitiesClass.randomAlphanumeric();
		registerPage.enterPassword(password);
		registerPage.enterConfirmPassword(password);
		registerPage.selectPrivacyPolicy();
		accountSuccessPage=	registerPage.clickOnContinue();

		//accountSuccessPage = new AccountSuccessPage(driver);
		String actualSuccessMessage = accountSuccessPage.retrieveAccountSuccessPageHeading();

		assertEquals(actualSuccessMessage, "Your Account Has Been Created!", "Account Success Page is not displayed..");

	}

	@Test(priority = 2)
	public void verifyRegisteringAnAccountByProvidingAllFields() {

		// registerPage = new RegisterPage(driver);
		registerPage.enterFirstName(UtilitiesClass.randomString().toUpperCase());
		registerPage.enterLastName(UtilitiesClass.randomString().toUpperCase());
		registerPage.enterEmailAddress(UtilitiesClass.randomString() + "@gmail.com");
		registerPage.enterTelephoneNumber(UtilitiesClass.randomNumber());
		String password = UtilitiesClass.randomAlphanumeric();
		registerPage.enterPassword(password);
		registerPage.enterConfirmPassword(password);
		registerPage.selectYesNewsLetterOption();
		registerPage.selectPrivacyPolicy();
		accountSuccessPage=	registerPage.clickOnContinue();

		//accountSuccessPage = new AccountSuccessPage(driver);
		String actualSuccessMessage = accountSuccessPage.retrieveAccountSuccessPageHeading();
		assertEquals(actualSuccessMessage, "Your Account Has Been Created!", "Account Success Page is not displayed..");

	}

	@Test(priority = 3)
	public void verifyRegisteringAnAccountByExistingEmailAddress() {

		// registerPage = new RegisterPage(driver);
		registerPage.enterFirstName(UtilitiesClass.randomString().toUpperCase());
		registerPage.enterLastName(UtilitiesClass.randomString().toUpperCase());
		driver.findElement(By.xpath("//input[@id='input-email']")).sendKeys("majeed81@gmail.com");
		registerPage.enterTelephoneNumber(UtilitiesClass.randomNumber());
		String password = UtilitiesClass.randomAlphanumeric();
		registerPage.enterPassword(password);
		registerPage.enterConfirmPassword(password);
		registerPage.selectYesNewsLetterOption();
		registerPage.selectPrivacyPolicy();
		accountSuccessPage=	registerPage.clickOnContinue();
		String actualWarningMessage = registerPage.retrieveDuplcateEmailAddressWarning();
		assertTrue(actualWarningMessage.contains("Warning: E-Mail Address is already registered!"));

	}

	@Test(priority = 4)
	public void verifyRegisteringAnAccountWithoutFillingAnyDetails() {

		// registerPage = new RegisterPage(driver);
		driver.findElement(By.xpath("//input[@type='submit']")).click();

		String actualPrivacyPolicyWarning = registerPage.retrievePrivacyPolicyWarning();

		assertTrue(actualPrivacyPolicyWarning.contains("Warning: You must agree to the Privacy Policy!"));

		String actualFirstNameWarning = registerPage.retrieveFirstNameWarning();

		assertTrue(actualFirstNameWarning.contains("First Name must be between 1 and 32 characters!"));

		String actualLastNameWarning = registerPage.retrieveLastNameWarning();

		assertTrue(actualLastNameWarning.contains("Last Name must be between 1 and 32 characters!"));

		String actualEmailWarning = registerPage.retrieveEmailWarning();

		assertTrue(actualEmailWarning.contains("E-Mail Address does not appear to be valid!"));
		String actualTelephoneWarning = registerPage.retrieveTelephoneWarning();

		assertTrue(actualTelephoneWarning.contains("Telephone must be between 3 and 32 characters!"));

		String actualPasswordWarning = registerPage.retrievePasswordWarning();

		assertTrue(actualPasswordWarning.contains("Password must be between 4 and 20 characters!"));

	}

}
