package test;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Excelutils {
	public static int getRowCount(String xl, String sheet)  {
        try {
            FileInputStream fi = new FileInputStream(xl); // to open a file path
            XSSFWorkbook wb = new XSSFWorkbook(fi); // to open sheet
            return wb.getSheet(sheet).getLastRowNum();
        } catch (Exception e) {
            return 0; 
        }
    }

    public static String getCellValString(String xl, String Sheet, int r, int c) {
        try {
            FileInputStream fi = new FileInputStream(xl);
            XSSFWorkbook wb = new XSSFWorkbook(fi);
            XSSFCell cell = wb.getSheet(Sheet).getRow(r).getCell(c); 

            if (cell.getCellType() == CellType.STRING) {
                return cell.getStringCellValue();
            } else {
               
            }
        } catch (Exception e) {
           
        }
        return ""; 
    }

	

}
