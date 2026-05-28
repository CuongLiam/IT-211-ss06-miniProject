package com.example.coursecatalog.service;

import com.example.coursecatalog.dto.request.CourseRequestDTO;
import com.example.coursecatalog.dto.response.CourseResponseDTO;
import org.springframework.data.domain.Page;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

public interface CourseService {

    Page<CourseResponseDTO> getAll(int page, int size, String sort);

    CourseResponseDTO getById(Long id);

    CourseResponseDTO create(CourseRequestDTO dto);

    CourseResponseDTO update(Long id, CourseRequestDTO dto);

    CourseResponseDTO patch(Long id, Map<String, Object> updates);

    void delete(Long id);

    CourseResponseDTO uploadImage(Long id, MultipartFile file);

    void deleteImage(Long id);
}