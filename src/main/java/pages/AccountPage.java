package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import net.bytebuddy.asm.Advice.This;

public class AccountPage {

	WebDriver driver;

	@FindBy(linkText = "Edit your account information")
	WebElement editYourAccountInformationOption;

	public AccountPage(WebDriver dr) {

		driver = dr;
		PageFactory.initElements(driver, this);
	}

	public boolean getDisplayStatusOfEditYourAccountInformationOption() {

		boolean displayStatus = editYourAccountInformationOption.isDisplayed();
		return displayStatus;
	}

}
