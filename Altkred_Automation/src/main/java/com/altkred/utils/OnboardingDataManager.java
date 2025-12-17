package com.altkred.utils;

import java.util.ArrayList;
import java.util.List;

public class OnboardingDataManager {
    private static OnboardingDataManager instance;
    private List<OnboardingData> onboardingData;
    private static final String EXCEL_PATH = 
    	    OnboardingDataManager.class.getClassLoader()
    	        .getResource("testData/OnboardingTestData.xlsx").getPath();

//    private static final String EXCEL_PATH = "\\src\\main\\resources\\testData\\OnboardingTestData.xlsx"; // update path
    private static final String SHEET_NAME = "Sheet1";

    private OnboardingDataManager() {
        onboardingData = new ArrayList<>();
        loadDataFromExcel();
    }

    public static OnboardingDataManager getInstance() {
        if (instance == null) {
            instance = new OnboardingDataManager();
        }
        return instance;
    }

    private void loadDataFromExcel() {
        try {
            // Get total number of rows
            int rowNum = 2;
            while (true) {
                String cellData = ExcelUtils.getCellData(EXCEL_PATH, SHEET_NAME, rowNum, 0);
                if (cellData == null || cellData.isEmpty()) break;
                rowNum++;
            }

            for (int i = 1; i < rowNum; i++) {
                OnboardingData obj = new OnboardingData(
                        ExcelUtils.getCellData(EXCEL_PATH, SHEET_NAME, i, 0), // workEmail
                        ExcelUtils.getCellData(EXCEL_PATH, SHEET_NAME, i, 1), // entityIdType
                        ExcelUtils.getCellData(EXCEL_PATH, SHEET_NAME, i, 2), // entityIdNumber
                        ExcelUtils.getCellData(EXCEL_PATH, SHEET_NAME, i, 3), // mobileNumber
                        ExcelUtils.getCellData(EXCEL_PATH, SHEET_NAME, i, 4), // identityPAN
                        ExcelUtils.getCellData(EXCEL_PATH, SHEET_NAME, i, 5), // identityNumberPAN
                        ExcelUtils.getCellData(EXCEL_PATH, SHEET_NAME, i, 6), // identityCIN
                        ExcelUtils.getCellData(EXCEL_PATH, SHEET_NAME, i, 7), // identityNumberCIN
                        ExcelUtils.getCellData(EXCEL_PATH, SHEET_NAME, i, 8), // identityGSTIN
                        ExcelUtils.getCellData(EXCEL_PATH, SHEET_NAME, i, 9), // identityNumberGSTIN
                        ExcelUtils.getCellData(EXCEL_PATH, SHEET_NAME, i, 10), // accountNumber1
                        ExcelUtils.getCellData(EXCEL_PATH, SHEET_NAME, i, 11), // ifscCode1
                        ExcelUtils.getCellData(EXCEL_PATH, SHEET_NAME, i, 12), // accountNumber2
                        ExcelUtils.getCellData(EXCEL_PATH, SHEET_NAME, i, 13), // ifscCode2
                        ExcelUtils.getCellData(EXCEL_PATH, SHEET_NAME, i, 14), // signatoryEmail
                        ExcelUtils.getCellData(EXCEL_PATH, SHEET_NAME, i, 15)  // representativeEmail
                );
                onboardingData.add(obj);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<OnboardingData> getOnboardingDataList() {
        return onboardingData;
    }

    public OnboardingData getDataByIndex(int index) {
        return onboardingData.get(index);
    }
}
