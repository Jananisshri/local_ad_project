package com.examly.springapp.service.impl;

import com.examly.springapp.model.Experience;
import com.examly.springapp.model.Resume;
import com.examly.springapp.model.User;
import com.examly.springapp.repository.ExperienceRepository;
import com.examly.springapp.repository.ResumeRepository;
import com.examly.springapp.repository.UserRepository;
import com.examly.springapp.service.ExperienceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ExperienceServiceImpl implements ExperienceService {

    @Autowired
    private ExperienceRepository experienceRepository;

    @Autowired
    private ResumeRepository resumeRepository;

    @Autowired
    private UserRepository userRepository;

    @Override
    public Experience addExperience(Long resumeId, Experience experience, String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Resume resume = resumeRepository.findByIdAndUser(resumeId, user)
                .orElseThrow(() -> new RuntimeException("Resume not found"));

        experience.setResume(resume);

        return experienceRepository.save(experience);
    }

    @Override
    public List<Experience> getExperiences(Long resumeId, String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Resume resume = resumeRepository.findByIdAndUser(resumeId, user)
                .orElseThrow(() -> new RuntimeException("Resume not found"));

        return experienceRepository.findByResume(resume);
    }

    @Override
    public Experience getExperience(Long resumeId, Long experienceId, String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Resume resume = resumeRepository.findByIdAndUser(resumeId, user)
                .orElseThrow(() -> new RuntimeException("Resume not found"));

        return experienceRepository.findByIdAndResume(experienceId, resume)
                .orElseThrow(() -> new RuntimeException("Experience not found"));
    }

    @Override
    public Experience updateExperience(Long resumeId, Long experienceId,
                                    Experience experience, String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Resume resume = resumeRepository.findByIdAndUser(resumeId, user)
                .orElseThrow(() -> new RuntimeException("Resume not found"));

        Experience existing = experienceRepository.findByIdAndResume(experienceId, resume)
                .orElseThrow(() -> new RuntimeException("Experience not found"));

        existing.setCompanyName(experience.getCompanyName());
        existing.setJobTitle(experience.getJobTitle());
        existing.setLocation(experience.getLocation());
        existing.setStartDate(experience.getStartDate());
        existing.setEndDate(experience.getEndDate());
        existing.setDescription(experience.getDescription());

        return experienceRepository.save(existing);
    }

    @Override
    public void deleteExperience(Long resumeId, Long experienceId, String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Resume resume = resumeRepository.findByIdAndUser(resumeId, user)
                .orElseThrow(() -> new RuntimeException("Resume not found"));

        Experience experience = experienceRepository
                .findByIdAndResume(experienceId, resume)
                .orElseThrow(() -> new RuntimeException("Experience not found"));

        experienceRepository.delete(experience);
    }
}