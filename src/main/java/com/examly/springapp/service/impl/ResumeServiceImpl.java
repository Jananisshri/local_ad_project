package com.examly.springapp.service.impl;

import com.examly.springapp.model.Resume;
import com.examly.springapp.model.User;
import com.examly.springapp.repository.ResumeRepository;
import com.examly.springapp.repository.UserRepository;
import com.examly.springapp.service.ResumeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ResumeServiceImpl implements ResumeService {

    @Autowired
    private ResumeRepository resumeRepository;

    @Autowired
    private UserRepository userRepository;

    @Override
    public Resume createResume(Resume resume, String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        resume.setUser(user);

        return resumeRepository.save(resume);
    }

    @Override
    public List<Resume> getMyResumes(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return resumeRepository.findByUser(user);
    }

    @Override
    public Resume getResume(Long id, String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return resumeRepository.findByIdAndUser(id, user)
                .orElseThrow(() -> new RuntimeException("Resume not found"));
    }

    @Override
    public Resume updateResume(Long id, Resume resume, String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Resume existing = resumeRepository.findByIdAndUser(id, user)
                .orElseThrow(() -> new RuntimeException("Resume not found"));

        existing.setTitle(resume.getTitle());
        existing.setSummary(resume.getSummary());
        existing.setStatus(resume.getStatus());
        existing.setTemplate(resume.getTemplate());

        return resumeRepository.save(existing);
    }

    @Override
    public void deleteResume(Long id, String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Resume resume = resumeRepository.findByIdAndUser(id, user)
                .orElseThrow(() -> new RuntimeException("Resume not found"));

        resumeRepository.delete(resume);
    }

    @Override
    public Resume duplicateResume(Long resumeId, String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Resume original = resumeRepository.findByIdAndUser(resumeId, user)
                .orElseThrow(() -> new RuntimeException("Resume not found"));

        Resume copy = new Resume();

        copy.setTitle(original.getTitle() + " (Copy)");
        copy.setSummary(original.getSummary());
        copy.setStatus(original.getStatus());
        copy.setTemplate(original.getTemplate());
        copy.setUser(user);

        return resumeRepository.save(copy);
    }
}