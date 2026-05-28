package com.hcmk24cntt1_nguyentuannhut_miniprojectcoursecatalog.repository;


import com.hcmk24cntt1_nguyentuannhut_miniprojectcoursecatalog.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository
        extends JpaRepository<Course,Long> {

}
