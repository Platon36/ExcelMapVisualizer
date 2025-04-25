package ru.vistar.demo.customers.service;

import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import ru.vistar.demo.customers.service.impl.CsvFileParserImpl;
import ru.vistar.demo.customers.service.impl.ExcelFileParserImpl;

@Component
public class FileParserFactory {
    
    private final CsvFileParserImpl csvParser;
    private final ExcelFileParserImpl excelParser;

    public FileParserFactory(
        CsvFileParserImpl csvParser,
        ExcelFileParserImpl excelParser
    ) {
        this.csvParser = csvParser;
        this.excelParser = excelParser;
    }

    public FileParser getParser(MultipartFile file) {
        String contentType = file.getContentType();
        String fileName = file.getOriginalFilename();

        if (contentType == null && fileName != null) {
            if (fileName.endsWith(".csv")) return csvParser;
            if (fileName.endsWith(".xlsx")) return excelParser;
        }

        if (isCsvFile(contentType, fileName)) {
            return csvParser;
        }

        if (isExcelFile(contentType, fileName)) {
            return excelParser;
        }

        throw new IllegalArgumentException("Unsupported file format");
    }

    private boolean isCsvFile(String contentType, String fileName) {
        return "text/csv".equalsIgnoreCase(contentType)
            || (fileName != null && fileName.toLowerCase().endsWith(".csv"));
    }

    private boolean isExcelFile(String contentType, String fileName) {
        return "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet".equalsIgnoreCase(contentType)
            || (fileName != null && fileName.toLowerCase().endsWith(".xlsx"));
    }
}