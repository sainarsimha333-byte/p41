package Excel;

import java.io.FileInputStream;
import java.io.IOException;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Excel_read {
    public static void main(String[] args) throws IOException {
        FileInputStream fi = new FileInputStream(System.getProperty("user.dir") + "\\ExcelFile\\" + "Empdata.xlsx");
        XSSFWorkbook workbook = new XSSFWorkbook(fi);
        XSSFSheet sheet = workbook.getSheet("Sheet1");

        int rowCount = sheet.getLastRowNum();

        // Get the number of cells in the first row (header)
        int cellCount = sheet.getRow(0).getLastCellNum();

        for (int r = 0; r <= rowCount; r++) {
            XSSFRow row = sheet.getRow(r);
            if (row == null) {
                System.out.println();
                continue;
            }
            for (int c = 0; c < cellCount; c++) {
                XSSFCell cell = row.getCell(c);
                // Handle null cells for blank columns
                String value = (cell == null) ? "" : cell.toString();
                System.out.print(value + " ");
            }
            System.out.println();
        }
        workbook.close();
        fi.close();
    }
}
