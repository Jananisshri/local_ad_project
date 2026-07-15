package com.examly.springapp.service;

import com.examly.springapp.model.Experience;

import java.util.List;

public interface ExperienceService {

    Experience addExperience(Long resumeId, Experience experience, String email);

    List<Experience> getExperiences(Long resumeId, String email);

    Experience getExperience(Long resumeId, Long experienceId, String email);

    Experience updateExperience(Long resumeId, Long experienceId, Experience experience, String email);

    void deleteExperience(Long resumeId, Long experienceId, String email);
}