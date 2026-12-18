package Utilites;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.DataProvider;

import java.io.FileInputStream;
import java.io.IOException;

public class datapage {

    @DataProvider(name = "saucedemo")
    public static Object[][] datapage() throws IOException {

        String path = "C:\\Users\\ADMIN\\Downloads\\saucedata.xlsx";

        String sheetname = "Data";

        try (FileInputStream fis = new FileInputStream(path);
             Workbook workbook = new XSSFWorkbook(fis)) {

            Sheet sheet = workbook.getSheet(sheetname);

            if (sheet == null) {
                throw new IllegalArgumentException("Sheet not found: " + sheetname);
            }

            if (sheet.getRow(0) == null) {
                throw new IllegalArgumentException(
                        "Header row is missing");
            }

            int rowcnt = sheet.getLastRowNum();
            int colcnt = sheet.getRow(0).getLastCellNum();


            Object[][] data = new Object[rowcnt][colcnt];

            DataFormatter format = new DataFormatter();

            for (int i = 1; i <= rowcnt; i++) {

                Row row = sheet.getRow(i);

                for (int j = 0; j < colcnt; j++) {

                    if (row == null || row.getCell(j) == null) {

                        data[i - 1][j] = "";

                    } else {

                        data[i - 1][j] =
                                format.formatCellValue(
                                        row.getCell(j));
                    }
                }
            }

            return data;
        }
    }
}