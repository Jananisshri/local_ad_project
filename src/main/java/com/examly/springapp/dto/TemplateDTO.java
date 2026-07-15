package com.examly.springapp.dto;

import lombok.Data;

@Data
public class TemplateDTO {

    private Long id;
    private String templateName;
    private String description;
    private String category;
    private String thumbnailUrl;
    private Boolean premium;
}