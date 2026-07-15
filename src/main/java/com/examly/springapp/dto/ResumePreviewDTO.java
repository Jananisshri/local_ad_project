package com.examly.springapp.dto;

import lombok.Data;

import java.util.List;

@Data
public class ResumePreviewDTO {

    private ResumeDTO resume;

    private List<EducationDTO> educations;

    private List<ExperienceDTO> experiences;

    private List<SkillDTO> skills;

    private List<ProjectDTO> projects;

    private List<CertificationDTO> certifications;
}