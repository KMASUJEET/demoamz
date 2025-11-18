package UTILITIES;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.DataProvider;

public class ExcelData {
	 @DataProvider(name = "ExcelData")
	    public Object[][] data_provider() throws IOException {
	        String path = ".\\ExcelDataInput\\Book.xlsx";
	        FileInputStream file = new FileInputStream(path);
	        XSSFWorkbook workbook = new XSSFWorkbook(file);
	        XSSFSheet sheet = workbook.getSheetAt(0); 
	        int rowCount = sheet.getPhysicalNumberOfRows();
	        int colCount = sheet.getRow(0).getPhysicalNumberOfCells();  
	        Object[][] data = new Object[rowCount - 1][colCount];
	        for (int i = 1; i < rowCount; i++) {
	            Row row = sheet.getRow(i);
	            for (int j = 0; j < colCount; j++) {
	                Cell cell = null;
	                if(row!=null) {
	                	cell=row.getCell(j,Row.MissingCellPolicy.RETURN_BLANK_AS_NULL);
	                }
	                if(cell==null) {
	                	data[i-1][j]="";
	                }           
	                else { 
	                data[i - 1][j] = cell.getStringCellValue();
	                }
	            }  
	        }
	        workbook.close();
	        file.close();
	        return data; 
	    }
	}
	  

