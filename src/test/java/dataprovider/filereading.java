package dataprovider;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTWorkbookPr;
import org.testng.annotations.DataProvider;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class filereading {
    @DataProvider(name="Exceldata")
    public static Object[][] getdata() throws InterruptedException {
        String path = "C:\\Users\\ADMIN\\Downloads\\testdata 1.xlsx";
        String Sheetname = "Login";
        Object[][] data;
        try (FileInputStream fis = new FileInputStream(path)) {
            Workbook workbook = new XSSFWorkbook(fis);
            Sheet sheet = workbook.getSheet(Sheetname);
            if (sheet == null) {
                System.out.println("Sheet not found");
                sheet = workbook.getSheetAt(0);
            }
            int rowcnt = sheet.getLastRowNum();
            int colcnt = sheet.getRow(0).getLastCellNum();
            data = new Object[rowcnt][colcnt];
            DataFormatter format = new DataFormatter();
            for (int i = 1; i <= rowcnt; i++) {
                Row row = sheet.getRow(i);
                for (int j = 0; j < colcnt; j++) {
                    if (row == null || row.getCell(j) == null) {
                        data[i - 1][j] = "";
                    } else {
                        data[i - 1][j] = format.formatCellValue(row.getCell(j));
                    }
                }
            }
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return data;
    }
}
