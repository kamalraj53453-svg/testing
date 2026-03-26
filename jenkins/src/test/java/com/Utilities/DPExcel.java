package com.Utilities;

import org.testng.annotations.DataProvider;
import java.io.InputStream;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class DPExcel {

    @DataProvider(name = "excelData", parallel = true)
    public Object[][] excelDataProvider() {

        String fileName = "testdata.xlsx";
        String sheetName = "Sheet1";

        Object[][] data = getExcelData(fileName, sheetName);

        if (data == null || data.length == 0) {
            throw new RuntimeException("Excel data is empty or file not found!");
        }

        return data;
    }

    public Object[][] getExcelData(String fileName, String sheetName) {

        String[][] data = null;

        try (
            InputStream is = getClass().getClassLoader().getResourceAsStream(fileName);
        ) {

            if (is == null) {
                throw new RuntimeException("Excel file NOT found in resources folder!");
            }

            try (XSSFWorkbook workbook = new XSSFWorkbook(is)) {

                XSSFSheet sheet = workbook.getSheet(sheetName);

                int rows = sheet.getPhysicalNumberOfRows();
                int cols = sheet.getRow(0).getLastCellNum();

                data = new String[rows - 1][cols];

                DataFormatter formatter = new DataFormatter();

                for (int i = 1; i < rows; i++) {
                    for (int j = 0; j < cols; j++) {

                        Cell cell = sheet.getRow(i).getCell(j);
                        data[i - 1][j] = formatter.formatCellValue(cell);
                    }
                }
            }

        } catch (Exception e) {
            System.out.println("Excel Error: " + e.getMessage());
        }

        return data;
    }
}