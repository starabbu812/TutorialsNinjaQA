package utils;

import java.io.File;
import java.io.IOException;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

public class UtilitiesClass {

	public static final int IMPLICIT_WAIT_TIME = 20;
	public static final int PAGE_WAIT_TIME = 5;

	public static String randomString() {

		return RandomStringUtils.randomAlphabetic(5);
	}

	public static String randomNumber() {

		return RandomStringUtils.randomNumeric(10);
	}

	public static String randomAlphanumeric() {

		String alphaNumeric = RandomStringUtils.randomAlphanumeric(10);
		return alphaNumeric + "@";
	}

	public static void getTestDataFromExcel(String sheetName) {

		XSSFWorkbook workbook = new XSSFWorkbook();
		XSSFSheet sheet = workbook.getSheet(sheetName);

		int rows = sheet.getLastRowNum();
		int columns = sheet.getRow(0).getLastCellNum();

		Object data[][] = new Object[rows][columns];

		for (int i = 0; i < rows; i++) {

			XSSFRow row = sheet.getRow(i + 1);

			for (int j = 0; j < columns; j++) { 

				XSSFCell cell = row.getCell(j);
				CellType cellType = cell.getCellType();
				

			}

		}

	}
	
	public static String captureScreenShot(WebDriver driver,String testName) {
		
		File srcScreenShot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		String destinationScreenShotPath = System.getProperty("user.dir") + "\\ScreensShots\\" + testName + ".png";

		try {
			FileHandler.copy(srcScreenShot, new File(destinationScreenShotPath));
		} catch (IOException e) {

			e.printStackTrace();
		}
		return destinationScreenShotPath;
		
	}

}
