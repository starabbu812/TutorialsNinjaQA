package experiments;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Iterator;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class POIDemo {

	public static void main(String[] args) throws IOException {

		File dataFile = new File("C:\\Users\\comp\\Desktop\\testData.xlsx");
		FileInputStream fileInputStream = new FileInputStream(dataFile);

		XSSFWorkbook workbook = new XSSFWorkbook(fileInputStream);
		int sheetCount = workbook.getNumberOfSheets();
		System.out.println("Total sheets :" + sheetCount);

		for (int i = 0; i < sheetCount; i++) {

			if (workbook.getSheetName(i).equalsIgnoreCase("SheetA")) {

				XSSFSheet sheet = workbook.getSheetAt(i);
				Iterator<Row> rows = sheet.iterator();
				Row firstRow = rows.next();
				Iterator<Cell> firstRowcells = firstRow.iterator();

				int c = 0;
				int testColumnPosition = 0;
				while (firstRowcells.hasNext()) {

					// System.out.println(firstRowcells.next().getStringCellValue());

					Cell firstRowCell = firstRowcells.next();

					if (firstRowCell.getStringCellValue().equalsIgnoreCase("data3")) {

						testColumnPosition = c;
					}
					c++;

				}
				System.out.println("Column position is :" + testColumnPosition);

			}

		}

	}

}
