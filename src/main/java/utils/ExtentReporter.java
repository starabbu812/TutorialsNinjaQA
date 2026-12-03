package utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentReporter {

	public static ExtentReports generateExtentReport() {

		ExtentReports extentReports = new ExtentReports();
		File extentReportFile = new File(
				System.getProperty("user.dir") + "\\test-output\\ExtentReports\\extentReport.html");
		ExtentSparkReporter sparkReporter = new ExtentSparkReporter(extentReportFile);

		sparkReporter.config().setDocumentTitle("Tutorials Ninja Automation Report"); // Title of report
		sparkReporter.config().setReportName("Tutorials Ninja Functional Testing"); // name of the report
		sparkReporter.config().setTheme(Theme.DARK);
		sparkReporter.config().setTimeStampFormat("dd/MM/YYYY hh:mm:ss");

		extentReports.attachReporter(sparkReporter);

		Properties configProperties = new Properties();

		File configPropFile = new File(System.getProperty("user.dir") + "\\src\\main\\java\\config\\config.properties");

		FileInputStream fisConfigProp;

		try {
			fisConfigProp = new FileInputStream(configPropFile);
			configProperties.load(fisConfigProp);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		extentReports.setSystemInfo("application URL", configProperties.getProperty("url"));
		extentReports.setSystemInfo("Browser Name", configProperties.getProperty("browserName"));
		extentReports.setSystemInfo("Email", configProperties.getProperty("validEmail"));
		extentReports.setSystemInfo("Password", configProperties.getProperty("validPassword"));
		extentReports.setSystemInfo("User Name", System.getProperty("user.name"));
		extentReports.setSystemInfo("Operating System Name", System.getProperty("os.name"));
		extentReports.setSystemInfo("Java Version Name", System.getProperty("java.version"));

		return extentReports;

	}

}
