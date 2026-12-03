package base;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import javax.swing.text.Utilities;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Listeners;

import com.github.dockerjava.api.model.Driver;

import utils.UtilitiesClass;

@Listeners(listeners.ApplicationListeners.class)
public class Base {

	WebDriver driver;
	public Properties properties;
	public Properties dataProperties;

	public Base() {

		dataProperties = new Properties();
		File datafile = new File(System.getProperty("user.dir") + "\\src\\main\\java\\testData\\testData.properties");

		try {
			FileInputStream dataFis = new FileInputStream(datafile);
			dataProperties.load(dataFis);

		} catch (Throwable e) {
			e.printStackTrace();
		}

		properties = new Properties();
		File file = new File(System.getProperty("user.dir") + "\\src\\main\\java\\config\\config.properties");

		try {
			FileInputStream fileInputStream = new FileInputStream(file);
			properties.load(fileInputStream);
		} catch (Throwable e) {

			e.printStackTrace();
		}

	}

	public WebDriver initializeBrowserAndOpenApplicationURL(String browserName) {

		if (browserName.equalsIgnoreCase("chrome")) {

			driver = new ChromeDriver();

		} else if (browserName.equalsIgnoreCase("firefox")) {

			driver = new FirefoxDriver();

		} else if (browserName.equalsIgnoreCase("edge")) {

			driver = new EdgeDriver();

		}
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(UtilitiesClass.IMPLICIT_WAIT_TIME));
		driver.manage().window().maximize();
		driver.get(properties.getProperty("url"));

		return driver;

	}

	public String generateTimeStamp() {

		Date date = new Date();
		return date.toString().replace(" ", "_").replace(":", "_");

	}
}
