package com.altkred.utils;

import java.io.*;
import java.util.*;

public class CSVUtils {

    public static List<String[]> readCSV(String fileName) {
        List<String[]> data = new ArrayList<>();

        try {
            ClassLoader classLoader = CSVUtils.class.getClassLoader();
            InputStream inputStream = classLoader.getResourceAsStream("testData/" + fileName);

            if (inputStream == null) {
                throw new FileNotFoundException("File not found: testData/" + fileName);
            }

            BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));
            String line;

            while ((line = reader.readLine()) != null) {
                data.add(line.split(","));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return data;
    }
}
