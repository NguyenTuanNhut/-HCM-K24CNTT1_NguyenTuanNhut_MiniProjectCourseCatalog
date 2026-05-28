package com.hcmk24cntt1_nguyentuannhut_miniprojectcoursecatalog.controller;

import com.hcmk24cntt1_nguyentuannhut_miniprojectcoursecatalog.dto.CourseRequestDTO;
import com.hcmk24cntt1_nguyentuannhut_miniprojectcoursecatalog.entity.Course;
import com.hcmk24cntt1_nguyentuannhut_miniprojectcoursecatalog.service.CourseService;
import jakarta.validation.Valid;

import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

@RestController
@RequestMapping("/api/courses")
public class CourseController {

    private final CourseService courseService;

    public CourseController(
            CourseService courseService) {
        this.courseService=courseService;
    }

    @GetMapping
    public ResponseEntity<Page<Course>>
    getAll(

            @RequestParam(defaultValue="0")
            int page,

            @RequestParam(defaultValue="5")
            int size,

            @RequestParam(defaultValue="id,asc")
            String sort){

        return ResponseEntity.ok(
                courseService.getAll(
                        page,size,sort));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Course>
    getById(
            @PathVariable Long id){

        return ResponseEntity.ok(
                courseService.getById(id));
    }

    @PostMapping
    public ResponseEntity<Course>
    create(
            @Valid
            @RequestBody
            CourseRequestDTO dto){

        return ResponseEntity
                .status(201)
                .body(
                        courseService
                                .create(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Course>
    update(
            @PathVariable Long id,
            @RequestBody CourseRequestDTO dto){

        return ResponseEntity.ok(
                courseService
                        .update(id,dto));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Course>
    patch(
            @PathVariable Long id,
            @RequestBody Map<String,Object> updates){

        return ResponseEntity.ok(
                courseService
                        .patch(id,updates));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void>
    delete(
            @PathVariable Long id){

        courseService.delete(id);

        return ResponseEntity
                .noContent()
                .build();
    }

    @PostMapping("/{id}/upload")
    public ResponseEntity<Course>
    uploadImage(

            @PathVariable Long id,

            @RequestParam("file")
            MultipartFile file){

        return ResponseEntity.ok(
                courseService
                        .uploadImage(id,file));
    }

    @DeleteMapping("/{id}/image")
    public ResponseEntity<Void>
    deleteImage(
            @PathVariable Long id){

        courseService
                .deleteImage(id);

        return ResponseEntity
                .noContent()
                .build();
    }

}
