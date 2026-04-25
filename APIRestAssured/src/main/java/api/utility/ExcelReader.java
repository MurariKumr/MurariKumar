package api.utility;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.DataProvider;

public class ExcelReader {
	@DataProvider(name="loginData")
	public Object[][] getExcelData() throws EncryptedDocumentException, IOException{
		FileInputStream file = new FileInputStream(CommonVariables.EXCEL_FILE_LOC);
		Workbook workbook = WorkbookFactory.create(file);
		Sheet sheet = workbook.getSheet(CommonVariables.LOGIN_EXCELWORKBOOK_NAME);
		int rowCount = sheet.getPhysicalNumberOfRows();
		int cellCount = sheet.getRow(0).getPhysicalNumberOfCells();
		DataFormatter formateData = new DataFormatter();
		Object obj[][] = new Object[rowCount-1][cellCount];
		for(int i=1; i<rowCount; i++) {
			for(int j=0; j<rowCount; j++) {
				obj[i-1][j] = formateData.formatCellValue(sheet.getRow(i).getCell(j));
			}
		}
		workbook.close();
		file.close();
		return obj;
	}
}