package ru.vistar.demo.customers.service.impl;

import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvValidationException;

import ru.vistar.demo.customers.service.FileParser;
import ru.vistar.demo.customers.service.dto.MarkerDTO;

@Component("csvParser")
public class CsvFileParserImpl implements FileParser {

    @Override
    public List<MarkerDTO> parse(MultipartFile file) throws IOException {
        List<MarkerDTO> markers = new ArrayList<>();

        try (Reader reader = new InputStreamReader(file.getInputStream());
            CSVReader csvReader = new CSVReader(reader)) {

            String[] nextLine;
            csvReader.skip(1); // Пропуск заголовка

            while (true) {
                try {
                    nextLine = csvReader.readNext();
                    if (nextLine == null) break;

                    MarkerDTO dto = new MarkerDTO();
                    dto.setLatitude(Double.valueOf(nextLine[0]));
                    dto.setLongitude(Double.valueOf(nextLine[1]));
                    dto.setType(nextLine[2]);
                    dto.setPrice(Double.valueOf(nextLine[3]));
                    dto.setAttributes(nextLine[4]);
                    dto.setIconId(nextLine[5]);
                    markers.add(dto);

                } catch (CsvValidationException e) {
                    // Обработка ошибки валидации CSV
                    throw new IOException("Error while parsing CSV-file: " + e.getMessage(), e);
                }
            }

        } catch (IOException e) {
            throw new IOException("Error while reading CSV-file:", e);
        }
        return markers;
    }
}