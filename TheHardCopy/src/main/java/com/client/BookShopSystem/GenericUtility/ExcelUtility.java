package com.client.BookShopSystem.GenericUtility;

import java.io.FileInputStream;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility {
	public static String path = "src/main/resources/Test Data/TestData.xlsx";

	public String getDataFromExcel(String sheetName, int rowNum, int cellNum) {
		String value = null;
		try {
			FileInputStream fis = new FileInputStream(path);
			Workbook workbook = WorkbookFactory.create(fis);
			value = workbook.getSheet(sheetName).getRow(rowNum).getCell(cellNum).getDateCellValue().toString();
			workbook.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return value;

	}

}
