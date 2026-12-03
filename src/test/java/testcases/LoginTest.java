package testcases;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import base.Base;
import net.bytebuddy.asm.Advice.AssignReturned.ToReturned;
import pages.AccountPage;
import pages.Homepage;
import pages.LoginPage;
import utils.UtilitiesClass;

public class LoginTest extends Base {

	//GOLBAL VARIABLES
	Homepage homepage;
	LoginPage loginPage;
	AccountPage accountPage;

	public LoginTest() {

		super();
	}

	public WebDriver driver;

	@BeforeMethod
	public void setUp() {

		driver = initializeBrowserAndOpenApplicationURL(properties.getProperty("browserName"));
		homepage = new Homepage(driver);
		/*
		 * homepage.clickOnMyAccount(); loginPage = homepage.selectLoginOption();
		 */
		loginPage = homepage.navigateToLoginPage();

	}

	@AfterMethod
	public void tearDown() {

		driver.quit();

	}

	@Test(priority = 1, dataProvider = "supplyTestData")
	public void verifyLoginWithValidCredentials(String email, String password) {

		// driver.findElement(By.id("input-email")).sendKeys(properties.getProperty("validEmail"));
		// driver.findElement(By.id("input-password")).sendKeys(properties.getProperty("validPassword"));
		
		/*
		 * driver.findElement(By.id("input-email")).sendKeys(email);
		 * driver.findElement(By.id("input-password")).sendKeys(password);
		 * driver.findElement(By.xpath("//input[@value='Login']")).click();
		 */

		// loginPage = new LoginPage(driver);
		/*
		 * loginPage.enterEmailAddress(email); loginPage.enterPassword(password);
		 * accountPage = loginPage.clickOnLoginButton();
		 */
		accountPage=loginPage.login(email, password);

		// accountPage = new AccountPage(driver);
		assertTrue(accountPage.getDisplayStatusOfEditYourAccountInformationOption());

	}

	@Test(priority = 2)
	public void verifyLoginWithInvalidCredentials() {

		// loginPage = new LoginPage(driver);
		loginPage.enterEmailAddress(UtilitiesClass.randomString() + "@gmail.com");
		loginPage.enterPassword(dataProperties.getProperty("invalidPassword"));

		// driver.findElement(By.id("input-email")).sendKeys(UtilitiesClass.randomString()
		// + "@gmail.com");
		// driver.findElement(By.id("input-password")).sendKeys(dataProperties.getProperty("invalidPassword"));
		// driver.findElement(By.xpath("//input[@value='Login']")).click();

		loginPage.clickOnLoginButton();

		String actualWarningMessage = loginPage.retrievEmailPasswordNotMatchingWaringMessageText();
		String expectedWarningMessage = dataProperties.getProperty("emailPasswordNoMatchWarning");
		assertEquals(actualWarningMessage, expectedWarningMessage,
				"Warning: No match for E-Mail Address and/or Password. not displayed");

	}

	@Test(priority = 3)
	public void verifyLoginWithoutCredentials() {

		// driver.findElement(By.id("input-email")).sendKeys(""); //
		driver.findElement(By.id("input-password")).sendKeys("");
		driver.findElement(By.xpath("//input[@value='Login']")).click();

		String actualWarningMessage = driver
				.findElement(
						By.xpath("//div[normalize-space()='Warning: No match for E-Mail Address and/or Password.']"))
				.getText();
		String expectedWarningMessage = dataProperties.getProperty("emailPasswordNoMatchWarning");
		assertEquals(actualWarningMessage, expectedWarningMessage,
				"Warning: No match for E-Mail Address and/or Password. not displayed");

		/*
		 * loginPage.clickOnLoginButton();
		 * 
		 * String actualWarningMessage =
		 * loginPage.retrievEmailPasswordNotMatchingWaringMessageText(); String
		 * expecteWarningMessage =
		 * dataProperties.getProperty("emailPasswordNoMatchWarning");
		 * assertEquals(actualWarningMessage, expecteWarningMessage,
		 * "Warning: No match for E-Mail Address and/or Password. not displayed");
		 */
	}

	// for providing data
	@DataProvider
	public Object[][] supplyTestData() {

		Object[][] data = { { "manju8123@gmail.com", "12345" }, { "diwaker1254@gmail.com", "12345" },
				{ "majeed81@gmail.com", "abdul81@" } };
		return data;

	}

}
