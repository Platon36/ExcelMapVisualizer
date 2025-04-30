package ru.vistar.demo.customers.service;

import java.io.IOException;

import org.springframework.web.multipart.MultipartFile;

import ru.vistar.demo.customers.service.dto.MapDTO;

public interface FileUploadService {
    MapDTO addMarkersToNewMap(MultipartFile file, MapDTO mapDto) throws IOException;
    MapDTO addMarkersToMap(Long mapId, MultipartFile file) throws IOException;
}