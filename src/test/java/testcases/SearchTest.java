package testcases;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.Base;
import pages.Homepage;
import pages.SearchPage;

public class SearchTest extends Base {

	//updated comment-Added more details
	Homepage homepage;
	SearchPage searchPage;

	public SearchTest() {
		super();
	}

	public WebDriver driver;

	@BeforeMethod
	public void setUp() {

		driver = initializeBrowserAndOpenApplicationURL(properties.getProperty("browserName"));
		homepage = new Homepage(driver);
	}

	@AfterMethod
	public void tearDown() {
		driver.quit();
	}

	@Test(priority = 1)
	public void verifySearchWithValidProduct() {
	
		homepage.enterProductIntoSearchBoxField("HP");
		searchPage = homepage.clickOnSearchButton();
		// searchPage = new SearchPage(driver);
		assertTrue(searchPage.displayStatusOfValidHPProduct());

	}

	@Test(priority = 2)
	public void verifySearchWithInValidProduct() {

		
		homepage.enterProductIntoSearchBoxField("bata");
		searchPage = homepage.clickOnSearchButton();
		//searchPage = new SearchPage(driver);

		String actualMesssage = searchPage.retrieveNoProductMessageText();
		assertEquals(actualMesssage, "There is no product that matches the search criteriaaa.");

	}

	@Test(priority = 3,dependsOnMethods = {"verifySearchWithInValidProduct"})
	public void verifySearchWithoutAnyProduct() {

		verifySearchWithInValidProduct();
		/*
		 * driver.findElement(By.xpath("//input[@name='search']")).sendKeys("");
		 * driver.findElement(By.xpath("//div[@id='search']/descendant::button")).click(
		 * ); String actualMessage = driver .findElement(By.
		 * xpath("//p[contains(text(),'There is no product that matches the search criter')]"
		 * )) .getText();
		 * 
		 * assertEquals(actualMessage,
		 * "There is no product that matches the search criteria.");
		 */

	}

}
