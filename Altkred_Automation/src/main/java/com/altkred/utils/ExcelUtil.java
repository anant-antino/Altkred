package com.altkred.utils;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtil {

    private static Sheet sheet;

    public static void loadSheet(String filePath, String sheetName) throws Exception {
        FileInputStream input = new FileInputStream(filePath);
        Workbook workbook = WorkbookFactory.create(input);
        sheet = workbook.getSheet(sheetName);
    }

    public static String getCellData(int row, int col) {
        return sheet.getRow(row).getCell(col).toString();
    }
}

