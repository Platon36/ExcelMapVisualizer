package ru.vistar.demo.customers.service.impl;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import org.springframework.security.access.AccessDeniedException;
import org.springframework.transaction.annotation.Transactional;
import ru.vistar.demo.customers.security.SecurityUtils;
import ru.vistar.demo.customers.domain.Map;
import ru.vistar.demo.customers.domain.Marker;
import ru.vistar.demo.customers.domain.User;
import ru.vistar.demo.customers.repository.MapRepository;
import ru.vistar.demo.customers.repository.MarkerRepository;
import ru.vistar.demo.customers.repository.UserRepository;
import ru.vistar.demo.customers.service.FileParserFactory;
import ru.vistar.demo.customers.service.FileUploadService;
import ru.vistar.demo.customers.service.dto.MapDTO;
import ru.vistar.demo.customers.service.dto.MarkerDTO;
import ru.vistar.demo.customers.service.mapper.MapMapper;

@Service
public class FileUploadServiceImpl implements FileUploadService {

    public FileUploadServiceImpl(ru.vistar.demo.customers.service.FileParserFactory parserFactory, ru.vistar.demo.customers.repository.MapRepository mapRepository, ru.vistar.demo.customers.repository.MarkerRepository markerRepository, ru.vistar.demo.customers.repository.UserRepository userRepository, ru.vistar.demo.customers.service.mapper.MapMapper mapMapper) {
        this.parserFactory = parserFactory;
        this.mapRepository = mapRepository;
        this.markerRepository = markerRepository;
        this.userRepository = userRepository;
        this.mapMapper = mapMapper;
    }

    private final FileParserFactory parserFactory;
    private final MapRepository mapRepository;
    private final MarkerRepository markerRepository;
    private final UserRepository userRepository;
    private final MapMapper mapMapper;

    @Override
    @Transactional
    public MapDTO addMarkersToMap(Long mapId, MultipartFile file) throws IOException {
        String currentUser = SecurityUtils.getCurrentUserLogin()
            .orElseThrow(() -> new AccessDeniedException("User not authenticated"));

        Map existingMap = mapRepository.findById(mapId)
            .orElseThrow(() -> new IllegalArgumentException("Map not found with ID: " + mapId));
        
        if (!existingMap.getUser().getLogin().equals(currentUser)) {
            throw new AccessDeniedException("User can not modify this map.");
        }
        List<Marker> newMarkers = parseAndSaveMarkers(file, existingMap);
        existingMap.getMarkers().addAll(newMarkers);
        
        return mapMapper.toDto(mapRepository.save(existingMap));
    }

    @Override
    @Transactional
    public MapDTO addMarkersToNewMap(MultipartFile file, MapDTO mapDto) throws IOException, IllegalArgumentException {
        User user = userRepository.findById(mapDto.getUserId())
            .orElseThrow(() -> new IllegalArgumentException("User not found"));

        Map newMap = createAndSaveMap(mapDto, user);
        List<Marker> markers = parseAndSaveMarkers(file, newMap);
        
        return mapMapper.toDto(newMap);
    }

    private Map createAndSaveMap(MapDTO dto, User user) {
        Map map = mapMapper.toEntity(dto);
        map.setUser(user);
        return mapRepository.save(map);
    }

    private List<Marker> parseAndSaveMarkers(MultipartFile file, Map map) throws IOException {
        return parserFactory.getParser(file).parse(file).stream()
            .map(dto -> createAndSaveMarker(dto, map))
            .collect(Collectors.toList());
    }

    private Marker createAndSaveMarker(MarkerDTO dto, Map map) {
        Marker marker = new Marker();
        marker.setLatitude(dto.getLatitude());
        marker.setLongitude(dto.getLongitude());
        marker.setType(dto.getType());
        marker.setPrice(dto.getPrice());
        marker.setAttributes(dto.getAttributes());
        marker.setIconId(dto.getIconId());
        marker.setMap(map);

        map.addMarker(marker);
        return markerRepository.save(marker);
    }
}