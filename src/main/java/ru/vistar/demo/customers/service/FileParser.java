package ru.vistar.demo.customers.service;

import java.io.IOException;
import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import ru.vistar.demo.customers.service.dto.MarkerRequestDTO;

public interface FileParser {
    List<MarkerRequestDTO> parse(MultipartFile file) throws IOException;
}