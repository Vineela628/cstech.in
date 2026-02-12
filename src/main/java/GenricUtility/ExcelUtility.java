package GenricUtility;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility {
	public String getSingleCellDataFromExcel(String sheetName, int rowIndex, int cellIndex) throws EncryptedDocumentException, IOException {

        FileInputStream fis = new FileInputStream(".\\src\\test\\resources\\TestData\\excelcalley.xlsx");
        Workbook wb = WorkbookFactory.create(fis);
        Cell c = wb.getSheet(sheetName).getRow(rowIndex).getCell(cellIndex);
        DataFormatter df = new DataFormatter();
        String value = df.formatCellValue(c);

        return value;
    }

}
