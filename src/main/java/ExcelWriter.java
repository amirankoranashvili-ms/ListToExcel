import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

public class ExcelWriter {

    public static void writeToExcel(String className, List<String[]> dataToWrite, String path) {
        Workbook workbook = new HSSFWorkbook();
        Sheet sheet = workbook.createSheet(className + " Data");

        int rowNum = 0;
        for (String[] rowData : dataToWrite) {
            writeRow(rowNum++, rowData, sheet);
        }

        saveWorkbook(workbook, path);
    }

    private static void writeRow(int rowNum, String[] rowData, Sheet sheet) {
        Row row = sheet.createRow(rowNum);

        for (int cellNum = 0; cellNum < rowData.length; cellNum++) {
            Cell cell = row.createCell(cellNum);
            cell.setCellValue(rowData[cellNum]);
        }

    }

    private static void saveWorkbook(Workbook workbook, String path) {
        try {
            FileOutputStream out = new FileOutputStream(new File(path + "output.xlsx"));
            workbook.write(out);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

}
