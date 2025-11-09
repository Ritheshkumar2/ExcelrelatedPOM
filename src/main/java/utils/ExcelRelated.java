package utils;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelRelated {
	
	public static String getData(String sheetName,int rowNum,int colNum) throws EncryptedDocumentException, IOException {
		String data = null;
		
		try {
			FileInputStream fis=new FileInputStream("");
			Workbook workbook=WorkbookFactory.create(fis);
			
			Sheet sheet=workbook.getSheet(sheetName);
			
			Row row=sheet.getRow(rowNum);
			Cell cell=row.getCell(colNum);
			
			data=cell.getStringCellValue();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return data;
		
	}

}
