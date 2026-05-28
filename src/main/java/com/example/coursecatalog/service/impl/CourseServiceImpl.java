package com.example.coursecatalog.service.impl;

import com.example.coursecatalog.dto.request.CourseRequestDTO;
import com.example.coursecatalog.dto.response.CourseResponseDTO;
import com.example.coursecatalog.entity.Course;
import com.example.coursecatalog.exception.ResourceNotFoundException;
import com.example.coursecatalog.mapper.CourseMapper;
import com.example.coursecatalog.repository.CourseRepository;
import com.example.coursecatalog.service.CourseService;
import com.example.coursecatalog.service.storage.FileStorageService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class CourseServiceImpl implements CourseService {

    private final CourseRepository courseRepository;

    private final FileStorageService fileStorageService;

    @Override
    public Page<CourseResponseDTO> getAll(int page, int size, String sort) {

        String[] sortParams = sort.split(",");

        String field = sortParams[0];

        Sort.Direction direction = Sort.Direction.ASC;

        if (sortParams.length > 1) {
            direction = Sort.Direction.fromString(sortParams[1]);
        }

        Sort sorting = Sort.by(direction, field);

        Pageable pageable = PageRequest.of(page, size, sorting);

        Page<Course> coursePage = courseRepository.findAll(pageable);

        return coursePage.map(CourseMapper::toResponse);
    }

    @Override
    public CourseResponseDTO getById(Long id) {

        Course course = findCourseById(id);

        return CourseMapper.toResponse(course);
    }

    @Override
    public CourseResponseDTO create(CourseRequestDTO dto) {

        Course course = CourseMapper.toEntity(dto);

        Course savedCourse = courseRepository.save(course);

        return CourseMapper.toResponse(savedCourse);
    }

    @Override
    public CourseResponseDTO update(Long id, CourseRequestDTO dto) {

        Course course = findCourseById(id);

        course.setName(dto.getName());
        course.setDescription(dto.getDescription());
        course.setPrice(dto.getPrice());

        Course updatedCourse = courseRepository.save(course);

        return CourseMapper.toResponse(updatedCourse);
    }

    @Override
    public CourseResponseDTO patch(Long id, Map<String, Object> updates) {

        Course course = findCourseById(id);

        if (updates.containsKey("name")) {
            course.setName((String) updates.get("name"));
        }

        if (updates.containsKey("description")) {
            course.setDescription((String) updates.get("description"));
        }

        if (updates.containsKey("price")) {
            course.setPrice(
                    Double.valueOf(updates.get("price").toString())
            );
        }

        Course updatedCourse = courseRepository.save(course);

        return CourseMapper.toResponse(updatedCourse);
    }

    @Override
    public void delete(Long id) {

        Course course = findCourseById(id);

        if (course.getImageUrl() != null) {
            fileStorageService.deleteFile(course.getImageUrl());
        }

        courseRepository.delete(course);
    }

    @Override
    public CourseResponseDTO uploadImage(Long id, MultipartFile file) {

        Course course = findCourseById(id);

        String imageUrl = fileStorageService.saveFile(file);

        if (course.getImageUrl() != null) {
            fileStorageService.deleteFile(course.getImageUrl());
        }

        course.setImageUrl(imageUrl);

        Course updatedCourse = courseRepository.save(course);

        return CourseMapper.toResponse(updatedCourse);
    }

    @Override
    public void deleteImage(Long id) {

        Course course = findCourseById(id);

        if (course.getImageUrl() == null) {
            throw new ResourceNotFoundException("Course does not have image");
        }

        fileStorageService.deleteFile(course.getImageUrl());

        course.setImageUrl(null);

        courseRepository.save(course);
    }

    private Course findCourseById(Long id) {

        return courseRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Course not found with id: " + id
                        )
                );
    }
}
