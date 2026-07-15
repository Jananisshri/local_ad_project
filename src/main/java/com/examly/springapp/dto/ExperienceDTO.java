package com.examly.springapp.dto;

import lombok.Data;

@Data
public class ExperienceDTO {

    private Long id;
    private String companyName;
    private String jobTitle;
    private String location;
    private String startDate;
    private String endDate;
    private String description;
}