package com.hcmk24cntt1_nguyentuannhut_miniprojectcoursecatalog.service;

import com.hcmk24cntt1_nguyentuannhut_miniprojectcoursecatalog.dto.CourseRequestDTO;
import com.hcmk24cntt1_nguyentuannhut_miniprojectcoursecatalog.entity.Course;
import org.springframework.data.domain.Page;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

public interface CourseService {

    Page<Course> getAll(
            int page,
            int size,
            String sort);

    Course getById(Long id);

    Course create(CourseRequestDTO dto);

    Course update(Long id,
                  CourseRequestDTO dto);

    Course patch(Long id,
                 Map<String,Object> updates);

    void delete(Long id);

    Course uploadImage(
            Long id,
            MultipartFile file);

    void deleteImage(Long id);

}
