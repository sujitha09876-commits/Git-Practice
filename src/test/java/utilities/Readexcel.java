package utilities;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.lang.reflect.Method;
import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.DataProvider;

public class Readexcel {
	// public static void main(String[] args) throws EncryptedDocumentException,
	// IOException { // // Readexcel re = new Readexcel(); // re.getData("Sheet1");
	// // // }

	@DataProvider(name = "testdata")
	public String[][] getData(Method m) throws IOException {
		// Creating a sheetname same as method that is calling this class
		String sheetname = m.getName();
		System.out.println(sheetname);

		// Create an object of File class to open xlsx file
		File f = new File("C:\\Users\\2440838\\Downloads\\Container#.xlsx");

		// Create an object of FileInputStream class to read excel file
		FileInputStream fis = new FileInputStream(f);

		// create object of XSSFWorkbook class
		XSSFWorkbook wb = new XSSFWorkbook(fis);

		// create object of XSSFSheet class & Read sheet inside the workbook by its name
		XSSFSheet sh = wb.getSheet(sheetname);

		// Find number of rows in excel file
		int totalrows = sh.getLastRowNum();
		System.out.println("Number of Rows:" + totalrows);
		Row rowCells = sh.getRow(0);

		// Find number of cells
		int totalcols = rowCells.getLastCellNum();
		System.out.println("Number of columns:" + totalcols);
		DataFormatter d = new DataFormatter();
		String testData[][] = new String[totalrows][totalcols];

		// Create a loop over all the rows of excel file to read it
		for (int i = 1; i <= totalrows; i++) {

			// Create a loop to print cell values in a row
			for (int j = 0; j < totalcols; j++) {
				testData[i - 1][j] = d.formatCellValue(sh.getRow(i).getCell(j));

				// Print Excel data in console
				System.out.println(testData[i - 1][j] + ",");
			}
		} // Return Excel data
		return testData;
	}
}
