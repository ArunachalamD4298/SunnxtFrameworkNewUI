package Utility;

import org.apache.poi.ss.usermodel.*;

import java.io.FileInputStream;
import java.io.IOException;


public class ExcelUtility {
	public static Object[][] readDataFromExcel(String sheetname, String path) throws IOException {

		FileInputStream fs=new FileInputStream(path);
		Workbook workbook = WorkbookFactory.create(fs);
		Sheet sheet = workbook.getSheet(sheetname);
		int rowsCount = sheet.getLastRowNum();
		int columnCount = sheet.getRow(0).getLastCellNum();

		Object[][] data=new Object[rowsCount-1][columnCount];
		for (int i=1;i<rowsCount;i++){
			Row row = sheet.getRow(i);
			for (int j=0;j<columnCount;j++){
				Cell cell = row.getCell(j);
				if (cell == null) {
					data[i-1][j] = "";
				} else {
					switch (cell.getCellType()){
					case NUMERIC:{
						data[i-1][j]=String.valueOf(((Double) cell.getNumericCellValue()).longValue());
						break;
					}
					case STRING:{
						data[i-1][j]=cell.getStringCellValue();
						break;
					}
					default:
						data[i-1][j] = cell.toString();
						break;
					}
				}
			}
		
		}
		workbook.close();
		fs.close();
		return data;
	}
}
