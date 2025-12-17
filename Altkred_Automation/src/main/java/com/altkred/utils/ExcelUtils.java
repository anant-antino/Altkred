package com.altkred.utils;

import org.apache.poi.ss.usermodel.*;

import java.io.File;
import java.io.FileInputStream;

public class ExcelUtils {

    public static String getCellData(String excelPath, String sheetName, int row, int col) {
        try {
        	System.out.println("Checking Excel File...");
        	System.out.println("Path: " + excelPath);
        	File f = new File(excelPath);
        	System.out.println("Exists? " + f.exists());
        	
            FileInputStream fis = new FileInputStream(excelPath);
            Workbook wb = WorkbookFactory.create(fis);
            System.out.println("Sheets:");
            for (int i = 0; i < wb.getNumberOfSheets(); i++) {
                System.out.println("  - " + wb.getSheetName(i));
            }
            Sheet sheet = wb.getSheet(sheetName);
            System.out.println("Sheet Found? " + (sheet != null));
            Row r = sheet.getRow(1);
            System.out.println("Row(1) Found? " + (r != null));

            Cell c = r.getCell(0);
            System.out.println("Cell Type = " + sheet.getRow(1).getCell(3).getCellType());

            System.out.println("Cell(1,0) Found? " + (c != null));
            return sheet.getRow(row).getCell(col).getStringCellValue();
        }
        catch (Exception e) {
            e.printStackTrace();
            return null;
        }
        
        
    }
}
