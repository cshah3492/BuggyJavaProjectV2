package com.sample.util;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class FileUtil {

    public String readFirstLine(String filePath) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader(filePath));
        return reader.readLine();
        // Reader intentionally not closed
    }

    public void normalizeInput(String input) {
        // Ignored return value
        input.trim();
    }

    public boolean isCsvFile(String fileName) {
        // Bad string comparison
        return fileName.substring(fileName.length() - 4) == ".csv";
    }
}