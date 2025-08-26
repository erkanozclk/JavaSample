package Selenium;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.openxml4j.exceptions.InvalidFormatException;

import java.io.*;

public class ExcelApachiPOI {

    public static void main(String[] args) throws IOException, InvalidFormatException {
        String filePath = "D:\\sampledoc.xls";

        // Open the Excel file
        FileInputStream fis = new FileInputStream(filePath);
        Workbook workbook = WorkbookFactory.create(fis);
        Sheet sheet = workbook.getSheet("Sheet1");

        // Iterate over rows and cells to read data
        for (Row row : sheet) {
            for (Cell cell : row) {
                switch (cell.getCellType()) {
                    case STRING:
                        System.out.print(cell.getStringCellValue() + "\t");
                        break;
                    case NUMERIC:
                        System.out.print(cell.getNumericCellValue() + "\t");
                        break;
                    case BOOLEAN:
                        System.out.print(cell.getBooleanCellValue() + "\t");
                        break;
                    default:
                        System.out.print("UNKNOWN\t");
                }
            }
            System.out.println();
        }

        // Modify cell value example (row 0, cell 0)
        Row firstRow = sheet.getRow(0);
        if (firstRow == null) {
            firstRow = sheet.createRow(0);
        }
        Cell firstCell = firstRow.getCell(0);
        if (firstCell == null) {
            firstCell = firstRow.createCell(0);
        }
        firstCell.setCellValue("coffee");

        // Close input stream before writing
        fis.close();

        // Write changes to the file using FileOutputStream
        FileOutputStream fos = new FileOutputStream(filePath);
        workbook.write(fos);
        fos.close();

        // Close workbook to free resources
        workbook.close();
    }
}



