package com.examly.springapp.dto;

import lombok.Data;

@Data
public class ProjectDTO {

    private Long id;
    private String projectTitle;
    private String description;
    private String technologiesUsed;
    private String projectLink;
    private String githubLink;
}