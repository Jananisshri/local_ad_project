package com.examly.springapp.dto;

import lombok.Data;

@Data
public class EducationDTO {

    private Long id;
    private String institution;
    private String degree;
    private String fieldOfStudy;
    private String startYear;
    private String endYear;
    private Double cgpa;
}