package com.hcmk24cntt1_nguyentuannhut_miniprojectcoursecatalog.service;

import com.hcmk24cntt1_nguyentuannhut_miniprojectcoursecatalog.dto.CourseRequestDTO;
import com.hcmk24cntt1_nguyentuannhut_miniprojectcoursecatalog.entity.Course;
import com.hcmk24cntt1_nguyentuannhut_miniprojectcoursecatalog.repository.CourseRepository;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

@Service
public class CourseServiceImpl implements CourseService {

    private final CourseRepository courseRepository;
    private final FileStorageService fileStorageService;

    public CourseServiceImpl(
            CourseRepository courseRepository,
            FileStorageService fileStorageService) {

        this.courseRepository = courseRepository;
        this.fileStorageService = fileStorageService;
    }

    @Override
    public Page<Course> getAll(
            int page,
            int size,
            String sort) {

        String[] sortArr = sort.split(",");

        Sort sorting = Sort.by(
                Sort.Direction.fromString(sortArr[1]),
                sortArr[0]
        );

        Pageable pageable =
                PageRequest.of(
                        page,
                        size,
                        sorting
                );

        return courseRepository.findAll(pageable);
    }

    @Override
    public Course getById(Long id) {

        return courseRepository.findById(id)
                .orElseThrow();
    }

    @Override
    public Course create(
            CourseRequestDTO dto) {

        Course course = new Course();

        course.setName(dto.getName());
        course.setDescription(dto.getDescription());
        course.setPrice(dto.getPrice());

        return courseRepository.save(course);
    }

    @Override
    public Course update(
            Long id,
            CourseRequestDTO dto) {

        Course course = getById(id);

        course.setName(dto.getName());
        course.setDescription(dto.getDescription());
        course.setPrice(dto.getPrice());

        return courseRepository.save(course);
    }

    @Override
    public Course patch(
            Long id,
            Map<String, Object> updates) {

        Course course = getById(id);

        if(updates.containsKey("name")){
            course.setName(
                    (String) updates.get("name"));
        }

        if(updates.containsKey("description")){
            course.setDescription(
                    (String) updates.get("description"));
        }

        if(updates.containsKey("price")){

            Object priceObj =
                    updates.get("price");

            Double price =
                    Double.valueOf(
                            priceObj.toString());

            course.setPrice(price);
        }

        return courseRepository.save(course);
    }

    @Override
    public void delete(Long id) {

        Course course = getById(id);

        if(course.getImageUrl()!=null){

            fileStorageService
                    .deleteFile(
                            course.getImageUrl());
        }

        courseRepository.delete(course);
    }

    @Override
    public Course uploadImage(
            Long id,
            MultipartFile file) {

        Course course = getById(id);

        if(course.getImageUrl()!=null){

            fileStorageService
                    .deleteFile(
                            course.getImageUrl());
        }

        String fileName =
                fileStorageService
                        .saveFile(file);

        course.setImageUrl(fileName);

        return courseRepository.save(course);
    }

    @Override
    public void deleteImage(
            Long id) {

        Course course = getById(id);

        if(course.getImageUrl()==null){

            throw new RuntimeException(
                    "No image found");
        }

        fileStorageService
                .deleteFile(
                        course.getImageUrl());

        course.setImageUrl(null);

        courseRepository.save(course);
    }

}
