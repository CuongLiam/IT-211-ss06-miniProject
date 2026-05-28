package com.example.coursecatalog.controller;

import com.example.coursecatalog.dto.request.CourseRequestDTO;
import com.example.coursecatalog.service.CourseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

@RestController
@RequestMapping("/api/courses")
@RequiredArgsConstructor
public class CourseController {

    private final CourseService courseService;

    @GetMapping
    public ResponseEntity<?> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "id,asc") String sort
    ) {

        return ResponseEntity.ok(
                courseService.getAll(page, size, sort)
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {

        return ResponseEntity.ok(
                courseService.getById(id)
        );
    }

    @PostMapping
    public ResponseEntity<?> create(
            @Valid @RequestBody CourseRequestDTO dto
    ) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(courseService.create(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(
            @PathVariable Long id,
            @Valid @RequestBody CourseRequestDTO dto
    ) {

        return ResponseEntity.ok(
                courseService.update(id, dto)
        );
    }

    @PatchMapping("/{id}")
    public ResponseEntity<?> patch(
            @PathVariable Long id,
            @RequestBody Map<String, Object> updates
    ) {

        return ResponseEntity.ok(
                courseService.patch(id, updates)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {

        courseService.delete(id);

        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{id}/upload")
    public ResponseEntity<?> uploadImage(
            @PathVariable Long id,
            @RequestParam("file") MultipartFile file
    ) {

        return ResponseEntity.ok(
                courseService.uploadImage(id, file)
        );
    }

    @DeleteMapping("/{id}/image")
    public ResponseEntity<?> deleteImage(
            @PathVariable Long id
    ) {

        courseService.deleteImage(id);

        return ResponseEntity.noContent().build();
    }
}