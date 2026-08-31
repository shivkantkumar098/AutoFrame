package com.autoframe.utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ExcelUtil {

    private static final Logger log = LogManager.getLogger(ExcelUtil.class);
    private static final String DATA_DIR = "src/test/resources/testdata/";

    private ExcelUtil() {}

    /**
     * Returns a 2D Object array suitable for use with TestNG {@code @DataProvider}.
     * Row 0 is treated as a header and skipped.
     */
    public static Object[][] getTestData(String fileName, String sheetName) {
        String path = DATA_DIR + fileName;
        try (FileInputStream fis = new FileInputStream(path);
             Workbook wb = new XSSFWorkbook(fis)) {

            Sheet sheet = wb.getSheet(sheetName);
            if (sheet == null) {
                throw new RuntimeException("Sheet '" + sheetName + "' not found in " + fileName);
            }
            int rows = sheet.getLastRowNum();
            int cols = sheet.getRow(0).getLastCellNum();
            Object[][] data = new Object[rows][cols];
            for (int r = 1; r <= rows; r++) {
                Row row = sheet.getRow(r);
                if (row == null) continue;
                for (int c = 0; c < cols; c++) {
                    data[r - 1][c] = cellValue(row.getCell(c));
                }
            }
            log.debug("Loaded {} rows from {}/{}", rows, fileName, sheetName);
            return data;

        } catch (IOException e) {
            throw new RuntimeException("Cannot read Excel: " + path, e);
        }
    }

    /**
     * Returns rows as a list of key-value maps keyed by the header row.
     */
    public static List<Map<String, String>> getTestDataAsMaps(String fileName, String sheetName) {
        String path = DATA_DIR + fileName;
        List<Map<String, String>> result = new ArrayList<>();
        try (FileInputStream fis = new FileInputStream(path);
             Workbook wb = new XSSFWorkbook(fis)) {

            Sheet sheet = wb.getSheet(sheetName);
            Row header = sheet.getRow(0);
            int cols = header.getLastCellNum();
            List<String> headers = new ArrayList<>();
            for (int c = 0; c < cols; c++) {
                headers.add(header.getCell(c).getStringCellValue().trim());
            }
            for (int r = 1; r <= sheet.getLastRowNum(); r++) {
                Row row = sheet.getRow(r);
                if (row == null) continue;
                Map<String, String> map = new HashMap<>();
                for (int c = 0; c < cols; c++) {
                    map.put(headers.get(c), String.valueOf(cellValue(row.getCell(c))));
                }
                result.add(map);
            }
        } catch (IOException e) {
            throw new RuntimeException("Cannot read Excel: " + path, e);
        }
        return result;
    }

    private static Object cellValue(Cell cell) {
        if (cell == null) return "";
        switch (cell.getCellType()) {
            case STRING:  return cell.getStringCellValue();
            case NUMERIC:
                if (org.apache.poi.ss.usermodel.DateUtil.isCellDateFormatted(cell)) {
                    return cell.getDateCellValue().toString();
                }
                double v = cell.getNumericCellValue();
                return (v == Math.floor(v)) ? String.valueOf((long) v) : String.valueOf(v);
            case BOOLEAN: return String.valueOf(cell.getBooleanCellValue());
            case FORMULA: return cell.getCellFormula();
            default:      return "";
        }
    }
}
