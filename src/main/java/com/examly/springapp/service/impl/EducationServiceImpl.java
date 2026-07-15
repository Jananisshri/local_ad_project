package com.examly.springapp.service.impl;

import com.examly.springapp.model.Education;
import com.examly.springapp.model.Resume;
import com.examly.springapp.model.User;
import com.examly.springapp.repository.EducationRepository;
import com.examly.springapp.repository.ResumeRepository;
import com.examly.springapp.repository.UserRepository;
import com.examly.springapp.service.EducationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EducationServiceImpl implements EducationService {

    @Autowired
    private EducationRepository educationRepository;

    @Autowired
    private ResumeRepository resumeRepository;

    @Autowired
    private UserRepository userRepository;

    @Override
    public Education getEducation(Long resumeId,
                                Long educationId,
                                String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Resume resume = resumeRepository.findByIdAndUser(resumeId, user)
                .orElseThrow(() -> new RuntimeException("Resume not found"));

        return educationRepository.findByIdAndResume(educationId, resume)
                .orElseThrow(() -> new RuntimeException("Education not found"));
    }

    @Override
    public void deleteEducation(Long resumeId,
                                Long educationId,
                                String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Resume resume = resumeRepository.findByIdAndUser(resumeId, user)
                .orElseThrow(() -> new RuntimeException("Resume not found"));

        Education education = educationRepository.findByIdAndResume(educationId, resume)
                .orElseThrow(() -> new RuntimeException("Education not found"));

        educationRepository.delete(education);
    }

    @Override
    public Education updateEducation(Long resumeId, Long educationId,
                                    Education education, String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Resume resume = resumeRepository.findByIdAndUser(resumeId, user)
                .orElseThrow(() -> new RuntimeException("Resume not found"));

        Education existing = educationRepository.findByIdAndResume(educationId, resume)
                .orElseThrow(() -> new RuntimeException("Education not found"));

        existing.setInstitution(education.getInstitution());
        existing.setDegree(education.getDegree());
        existing.setFieldOfStudy(education.getFieldOfStudy());
        existing.setStartYear(education.getStartYear());
        existing.setEndYear(education.getEndYear());
        existing.setCgpa(education.getCgpa());

        return educationRepository.save(existing);
    }

   

    @Override
    public Education addEducation(Long resumeId,
                                  Education education,
                                  String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Resume resume = resumeRepository
                .findByIdAndUser(resumeId, user)
                .orElseThrow(() -> new RuntimeException("Resume not found"));

        education.setResume(resume);

        return educationRepository.save(education);
    }

    @Override
    public List<Education> getEducations(Long resumeId,
                                         String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Resume resume = resumeRepository
                .findByIdAndUser(resumeId, user)
                .orElseThrow(() -> new RuntimeException("Resume not found"));

        return educationRepository.findByResume(resume);
    }
}