package utils;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
public class ExcelUtils {



    private Sheet sheet;

    public ExcelUtils(String excelPath, String sheetName) {
        try {
            FileInputStream fis = new FileInputStream(excelPath);
            Workbook workbook = new XSSFWorkbook(fis);
            sheet = workbook.getSheet(sheetName);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public int getRowCount() {
        return sheet.getLastRowNum();
    }

    public int getColumnCount() {
        return sheet.getRow(0).getLastCellNum();
    }

    public String getCellData(int row, int col) {
        Row r = sheet.getRow(row);
        Cell c = r.getCell(col);

        return c.getStringCellValue();
    }

    public Object[][] getData() {
        int rows = getRowCount();
        int cols = getColumnCount();
        Object[][] data = new Object[rows][cols];

        for (int i = 1; i <= rows; i++) { // skip header
            for (int j = 0; j < cols; j++) {
                data[i - 1][j] = getCellData(i, j);
            }
        }
        return data;
    }


}
