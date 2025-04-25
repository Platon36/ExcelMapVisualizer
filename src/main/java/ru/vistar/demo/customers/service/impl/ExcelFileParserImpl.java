package ru.vistar.demo.customers.service.impl;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import ru.vistar.demo.customers.service.FileParser;
import ru.vistar.demo.customers.service.dto.MarkerRequestDTO;

@Component("excelParser")
public class ExcelFileParserImpl implements FileParser {

    @Override
    public List<MarkerRequestDTO> parse(MultipartFile file) throws IOException {
        List<MarkerRequestDTO> markers = new ArrayList<>();
        try (Workbook workbook = new XSSFWorkbook(file.getInputStream())) {
            Sheet sheet = workbook.getSheetAt(0);
            for (Row row : sheet) {
                if (row.getRowNum() == 0) continue;

                try {
                    MarkerRequestDTO dto = new MarkerRequestDTO();
                    dto.setLatitude(getNumericValue(row, 0));
                    dto.setLongitude(getNumericValue(row, 1));
                    dto.setType(getStringValue(row, 2));
                    dto.setPrice(getNumericValue(row, 3));
                    dto.setAttributes(getStringValue(row, 4));
                    dto.setIconId(getStringValue(row, 5));

                    markers.add(dto);
                } catch (Exception e) {
                    // Логирование ошибки или обработка некорректной строки
                    System.err.println("Error while parsing "  + row.getRowNum() + " row in Excel-file: " + e.getMessage());
                }
            }
        } catch (IOException e) {
            throw new IOException("Error while reading Excel-file", e);
        }
        return markers;
    }

    private double getNumericValue(Row row, int cellIndex) {
        Cell cell = row.getCell(cellIndex, Row.MissingCellPolicy.RETURN_BLANK_AS_NULL);
        if (cell == null) {
            throw new IllegalArgumentException("Cell " + cellIndex + " is null");
        }
        return cell.getNumericCellValue();
    }

    private String getStringValue(Row row, int cellIndex) {
        Cell cell = row.getCell(cellIndex, Row.MissingCellPolicy.RETURN_BLANK_AS_NULL);
        if (cell == null) {
            throw new IllegalArgumentException("Cell " + cellIndex + " is null");
        }
        return cell.getStringCellValue();
    }
}