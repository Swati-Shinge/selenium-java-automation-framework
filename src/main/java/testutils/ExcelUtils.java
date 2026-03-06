package testutils;

import java.io.FileInputStream;
import org.apache.poi.ss.usermodel.*;

public class ExcelUtils {

    public static Object[][] getTestData(String sheetName) {

        Object[][] data = null;

        try {

            FileInputStream fis =
                    new FileInputStream("src/test/resources/testdata.xlsx");

            Workbook workbook = WorkbookFactory.create(fis);

            Sheet sheet = workbook.getSheet(sheetName);

            int rows = sheet.getPhysicalNumberOfRows();
            int cols = sheet.getRow(0).getPhysicalNumberOfCells();

            data = new Object[rows-1][cols];

            for(int i=1;i<rows;i++) {

                for(int j=0;j<cols;j++) {

                    data[i-1][j] =
                            sheet.getRow(i).getCell(j).toString();
                }
            }

        } catch(Exception e) {

            e.printStackTrace();
        }

        return data;
    }
}