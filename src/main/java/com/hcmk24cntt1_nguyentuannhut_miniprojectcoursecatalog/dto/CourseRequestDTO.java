package com.hcmk24cntt1_nguyentuannhut_miniprojectcoursecatalog.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CourseRequestDTO {

    @NotBlank
    private String name;

    private String description;

    @Positive
    private Double price;

    //getter setter
}
