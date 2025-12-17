package com.altkred.dataproviders;

import org.testng.annotations.DataProvider;
import com.altkred.utils.CSVUtils;
import java.util.List;

public class RegistrationDataProvider {

    @DataProvider(name = "registrationUsers")
    public Object[][] getUsers() {

        List<String[]> csvData = CSVUtils.readCSV("userData.csv");

        Object[][] data = new Object[csvData.size()][1];

        for (int i = 0; i < csvData.size(); i++) {
            data[i][0] = csvData.get(i);  // each row array
        }

        return data;
    }
}
