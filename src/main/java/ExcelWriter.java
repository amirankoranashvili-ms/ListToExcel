import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.streaming.SXSSFWorkbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

public class ExcelWriter implements AutoCloseable {

    private final Workbook workbook;
    private Sheet currentSheet;
    private int rowPointer;

    public ExcelWriter() {
        this.workbook = new SXSSFWorkbook();
    }

    public void addSheet(String sheetTitle) {
        currentSheet = workbook.createSheet(sheetTitle);
        rowPointer = 0;
    }

    public void writeRow(String[] rowData) {
        if (rowData == null) throw new IllegalArgumentException("rowData cannot be null.");
        if (currentSheet == null) throw new IllegalStateException("Sheet is null. addSheet() must be called before.");

        Row row = currentSheet.createRow(rowPointer++);
        for (int cellNum = 0; cellNum < rowData.length; cellNum++) {
            Cell cell = row.createCell(cellNum);
            cell.setCellValue(rowData[cellNum]);
        }
    }

    public void writeRows(List<String[]> rowsData) {
        if (rowsData == null) throw new IllegalArgumentException("rowsData cannot be null.");
        if (rowsData.isEmpty()) throw new IllegalArgumentException("rowsData is empty.");

        rowsData.forEach(this::writeRow);
    }

    public void save(String path) {
        File file = new File(path);
        try (FileOutputStream out = new FileOutputStream(file)) {
            workbook.write(out);
        } catch (FileNotFoundException e) {
            throw new RuntimeException("File was not found.");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void close() throws Exception {
        workbook.close();
    }

}
