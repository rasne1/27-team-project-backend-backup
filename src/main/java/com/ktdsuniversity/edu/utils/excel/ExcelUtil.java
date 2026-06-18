package com.ktdsuniversity.edu.utils.excel;

import com.ktdsuniversity.edu.utils.excel.annotation.ExcelAssociation;
import com.ktdsuniversity.edu.utils.excel.annotation.ExcelColumn;
import com.ktdsuniversity.edu.utils.excel.handler.TargetFieldHandler;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.streaming.SXSSFWorkbook;

import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class ExcelUtil {
    private ExcelUtil() {
    }
    /**
     * 데이터를 받아 엑셀 파일을 지정된 경로에 직접 저장하는 메서드
     * @param dataList      엑셀에 담을 데이터 리스트
     * @param clazz         데이터 클래스 타입
     * @param sheetName     시트 이름
     * @param fileName      저장할 파일의 이름
     */
    public static <T> void excelDownload(List<T> dataList, Class<T> clazz, String sheetName, String fileName) {
        Workbook workbook = createExcel(dataList, clazz, sheetName);

        String homePath = System.getProperty("user.home");
        java.io.File downloadDir = new java.io.File(homePath + java.io.File.separator + "Downloads");
        if (!downloadDir.exists()) {
            downloadDir.mkdirs();
        }

        java.io.File excelFile = new java.io.File(downloadDir, fileName + ".xlsx");

        try (workbook; FileOutputStream fileOut = new FileOutputStream(excelFile)) {
            workbook.write(fileOut);
        } catch (IOException e) {
            throw new RuntimeException("엑셀 파일 저장 중 오류가 발생");
        } finally {
            if (workbook instanceof SXSSFWorkbook sxsfWorkbook) {
                sxsfWorkbook.dispose();
            }
        }
    }

    public static <T> Workbook createExcel(List<T> dataList, Class<T> clazz, String sheetName) {
        if (clazz == null) {
            throw new IllegalArgumentException("class는 필수 값");
        }
        if (sheetName == null || sheetName.isBlank()) {
            sheetName = "Sheet1";
        }

        List<TargetFieldHandler> handlers = new ArrayList<>();
        collectFields(clazz, new ArrayList<>(), handlers);

        handlers.sort(Comparator.comparingInt(TargetFieldHandler::getOrder));

        if (handlers.isEmpty()){
            throw new IllegalArgumentException("@ExcelColumn으로 지정된 필드가 없음");
        }

        Workbook workbook = new SXSSFWorkbook();
        Sheet sheet = workbook.createSheet(sheetName);

        Row headerRow = sheet.createRow(0);
        for (int i = 0; i < handlers.size(); i++) {
            headerRow.createCell(i).setCellValue(handlers.get(i).getHeaderName());
        }

        dataList = dataList == null ? List.of() : dataList;
        try {
            int rowIndex = 1;
            for (T data : dataList) {
                Row row = sheet.createRow(rowIndex++);
                for (int i = 0; i < handlers.size(); i++) {
                    TargetFieldHandler handler = handlers.get(i);
                    Object value = handler.getValue(data);
                    setCellValue(row, i, value);
                }
            }
        } catch (IllegalAccessException e) {
            throw new RuntimeException("엑셀 데이터 추출 중 에러 발생");
        }

        return workbook;
    }

    private static void collectFields(Class<?> clazz, List<Field> currentPath, List<TargetFieldHandler> result) {
        if (clazz == null || clazz == Object.class) {
            return;
        }

        collectFields(clazz.getSuperclass(), currentPath, result);

        for (Field field : clazz.getDeclaredFields()) {
            List<Field> newPath = new ArrayList<>(currentPath);
            newPath.add(field);

            if (field.isAnnotationPresent(ExcelColumn.class)) {
                ExcelColumn ann = field.getAnnotation(ExcelColumn.class);
                result.add(new TargetFieldHandler(newPath, ann));

            } else if (field.isAnnotationPresent(ExcelAssociation.class)) {
                collectFields(field.getType(), newPath, result);
            }
        }
    }

    private static void setCellValue(Row row, int columnIndex, Object value) {
        Cell cell = row.createCell(columnIndex);
        if (value == null) {
            cell.setCellValue("");
        } else if (value instanceof Number number) {
            cell.setCellValue(number.doubleValue());
        } else if (value instanceof Boolean bool) {
            cell.setCellValue(bool);
        } else {
            cell.setCellValue(value.toString());
        }
    }
}