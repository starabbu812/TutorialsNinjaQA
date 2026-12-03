package experiments;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class PoiDemo2 {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		ArrayList<Object> alist = getData("a1@gmail.com");
		System.out.println(alist);

	}

	public static ArrayList<Object> getData(String testcasename) throws IOException {

		ArrayList<Object> alist = new ArrayList<Object>();

		FileInputStream fis = new FileInputStream("C:\\Users\\comp\\Desktop\\testData.xlsx");

		XSSFWorkbook workbook = new XSSFWorkbook(fis);

		int sheetCount = workbook.getNumberOfSheets();

		for (int i = 0; i < sheetCount; i++) {

			if (workbook.getSheetName(i).equalsIgnoreCase("SheetA")) {

				XSSFSheet sheet = workbook.getSheetAt(i);

				Iterator<Row> rows = sheet.iterator();

				Row firstRow = rows.next();

				Iterator<Cell> cells = firstRow.iterator();

				int c = 0;

				int columnpostion = 0;

				while (cells.hasNext()) {

					Cell cell = cells.next();

					if (cell.getStringCellValue().equalsIgnoreCase("Tests")) {

						columnpostion = c;

					}

					c++;

				}

				while (rows.hasNext()) {

					Row row = rows.next();

					Cell cell = row.getCell(columnpostion);

					if (cell.getStringCellValue().equalsIgnoreCase(testcasename)) {

						Iterator<Cell> citr = row.iterator();

						while (citr.hasNext()) {

							Cell cellvalue = citr.next();

							if (cellvalue.getCellType() == CellType.STRING) {

								alist.add(cellvalue.getStringCellValue());

							} else {

								alist.add(cellvalue.getNumericCellValue());

							}

						}

					}

				}

				workbook.close();

			}

		}

		return alist;

	}

}
