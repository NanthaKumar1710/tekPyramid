package com.spotify.genericUtility.fileutility;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility {

	/**
	 * 
	 * This method will get the data from excel file
	 * 
	 * @param sheetName
	 * @param rowNum
	 * @param cellNum
	 * @return
	 * @throws EncryptedDocumentException
	 * @throws IOException
	 */
	public String getDataFromExcel(String sheetName, int rowNum, int cellNum)
			throws EncryptedDocumentException, IOException {

		FileInputStream fis = new FileInputStream("./src/test/resources/TestScriptDataFiles/TestScriptData.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		String data = wb.getSheet(sheetName).getRow(rowNum).getCell(cellNum).toString();
		wb.close();
		return data;
	}

	/**
	 * This method will count the how many data rows present in the excel
	 * 
	 * @param sheetName
	 * @return int
	 * @throws Throwable
	 */

	public int getRowCount(String sheetName) throws Throwable {
		FileInputStream fis = new FileInputStream("./src/test/resources/TestScriptDataFiles/TestScriptData.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		int rowCount = wb.getSheet(sheetName).getLastRowNum();
		wb.close();
		return rowCount;

	}

	/**
	 * This method will insert the date into excel file
	 * 
	 * @param sheetName
	 * @param rowNum
	 * @param cellNum
	 * @param data
	 * @throws Throwable
	 * @throws IOException
	 */
	@SuppressWarnings("deprecation")
	public void setDataIntoExcel(String sheetName, int rowNum, int cellNum, String data) throws Throwable, IOException {
		FileInputStream fis = new FileInputStream("./src/test/resources/TestScriptDataFiles/TestScriptData.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
	    Sheet sheet = wb.getSheet(sheetName);

	
		Row row = sheet.getRow(rowNum);
		if (row == null) {
			row = sheet.createRow(rowNum);
		}
		Cell cell = row.getCell(cellNum);
		if (cell == null) {
			cell = row.createCell(cellNum);
		}
		//Cell cell = wb.getSheet(sheetName).getRow(rowNum).createCell(cellNum);
		cell.setCellType(CellType.STRING);
		cell.setCellValue(data);
		//wb.getSheet(sheetName).getRow(rowNum).createCell(cellNum, CellType.STRING).setCellValue(data);
		
		FileOutputStream fos = new FileOutputStream("./src/test/resources/TestScriptDataFiles/TestScriptData.xlsx");
		wb.write(fos);
		wb.close();
	}
	
	public int getCellCount(String sheetName) throws Throwable {
		FileInputStream fis = new FileInputStream("./src/test/resources/TestScriptDataFiles/TestScriptData.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		int cellCount = wb.getSheet(sheetName).getRow(0).getLastCellNum();
		wb.close();
		return cellCount;

	}
}
