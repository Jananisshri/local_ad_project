package com.examly.springapp.dto;

import lombok.Data;

@Data
public class SkillDTO {

    private Long id;
    private String skillName;
    private String proficiencyLevel;
}