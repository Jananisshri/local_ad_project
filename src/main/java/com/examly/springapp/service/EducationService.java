package com.examly.springapp.service;

import com.examly.springapp.model.Education;

import java.util.List;

public interface EducationService {

    Education addEducation(Long resumeId, Education education, String email);

    List<Education> getEducations(Long resumeId, String email);

    Education getEducation(Long resumeId, Long educationId, String email);

    Education updateEducation(Long resumeId, Long educationId, Education education, String email);

    void deleteEducation(Long resumeId, Long educationId, String email);
}