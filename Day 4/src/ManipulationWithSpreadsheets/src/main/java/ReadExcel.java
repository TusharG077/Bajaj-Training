import org.apache.poi.ss.usermodel.*;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class ReadExcel {
    public static void main(String[] args) throws Exception {
        FileInputStream fis = new FileInputStream("employee.xlsx");
        Workbook wb = WorkbookFactory.create(fis);
        Sheet sheet = wb.getSheetAt(0);

        for(Row row : sheet){
            for(Cell cell : row){
                switch (cell.getCellType()){
                    case STRING:
                        System.out.print(cell.getStringCellValue()+" ");
                        break;
                    case NUMERIC:
                        System.out.print(cell.getNumericCellValue()+" ");
                        break;
                }
            }
            System.out.println();
        }
        wb.close();
        fis.close();
    }
}
