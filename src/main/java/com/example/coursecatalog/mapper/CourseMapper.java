package com.example.coursecatalog.mapper;

import com.example.coursecatalog.dto.request.CourseRequestDTO;
import com.example.coursecatalog.dto.response.CourseResponseDTO;
import com.example.coursecatalog.entity.Course;

public class CourseMapper {

    public static Course toEntity(CourseRequestDTO dto) {
        return Course.builder()
                .name(dto.getName())
                .description(dto.getDescription())
                .price(dto.getPrice())
                .build();
    }

    public static CourseResponseDTO toResponse(Course course) {
        return CourseResponseDTO.builder()
                .id(course.getId())
                .name(course.getName())
                .description(course.getDescription())
                .price(course.getPrice())
                .imageUrl(course.getImageUrl())
                .build();
    }
}