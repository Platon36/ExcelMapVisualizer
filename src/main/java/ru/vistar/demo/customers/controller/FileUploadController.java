package ru.vistar.demo.customers.controller;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import ru.vistar.demo.customers.domain.Map;
import ru.vistar.demo.customers.domain.Marker;
import ru.vistar.demo.customers.domain.User;
import ru.vistar.demo.customers.repository.MapRepository;
import ru.vistar.demo.customers.repository.MarkerRepository;
import ru.vistar.demo.customers.repository.UserRepository;
import ru.vistar.demo.customers.service.FileParser;
import ru.vistar.demo.customers.service.FileParserFactory;
import ru.vistar.demo.customers.service.dto.MapRequestDTO;
import ru.vistar.demo.customers.service.dto.MapResponseDTO;
import ru.vistar.demo.customers.service.dto.MarkerRequestDTO;

@RestController
@RequestMapping("/api/upload")
public class FileUploadController {

    private final FileParserFactory parserFactory;
    private final MapRepository mapRepository;
    private final MarkerRepository markerRepository;
    private final UserRepository userRepository;

    public FileUploadController(FileParserFactory parserFactory,
                               MapRepository mapRepository,
                               MarkerRepository markerRepository,
                               UserRepository userRepository) {
        this.parserFactory = parserFactory;
        this.mapRepository = mapRepository;
        this.markerRepository = markerRepository;
        this.userRepository = userRepository;
    }

    @PostMapping
    public ResponseEntity<?> uploadMarkersFromFile(
        @RequestParam("file") MultipartFile file,
        @ModelAttribute MapRequestDTO mapDto,
        @RequestHeader("Authorization") String token
        ) {
        if (file.isEmpty()) {
            return ResponseEntity.badRequest().body("File is empty.");
        }

        try {

            User user = userRepository.findById(mapDto.getUserId())
                    .orElseThrow(() -> new IllegalArgumentException("User not found"));
                    
            Map newMap = new Map();
            newMap.setTitle(mapDto.getTitle());
            newMap.setPublic(mapDto.getIsPublic());
            newMap.setUser(user);
            newMap.setCreatedDate(LocalDateTime.now());
            newMap.setModifiedDate(LocalDateTime.now());
            Map savedMap = mapRepository.save(newMap);

            
            FileParser parser = parserFactory.getParser(file);
            List<MarkerRequestDTO> markers = parser.parse(file);

            List<Marker> savedMarkers = markers.stream().map(dto -> {
                Marker marker = new Marker();
                marker.setLatitude(dto.getLatitude());
                marker.setLongitude(dto.getLongitude());
                marker.setType(dto.getType());
                marker.setPrice(dto.getPrice());
                marker.setAttributes(dto.getAttributes());
                marker.setIconId(dto.getIconId());
                marker.setMap(savedMap);
                return markerRepository.save(marker);
            }).collect(Collectors.toList());

            // 4. Prepare response
            MapResponseDTO responseDTO = new MapResponseDTO(
                    savedMap.getId(),
                    savedMap.getTitle(),
                    savedMap.isPublic(),
                    savedMap.getCreatedDate(),
                    savedMap.getModifiedDate(),
                    user.getId()
            );

            return ResponseEntity.ok(responseDTO);
        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Error processing file: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}