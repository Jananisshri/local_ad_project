package com.examly.springapp.service.impl;

import com.examly.springapp.model.Resume;
import com.examly.springapp.model.Skill;
import com.examly.springapp.model.User;
import com.examly.springapp.repository.ResumeRepository;
import com.examly.springapp.repository.SkillRepository;
import com.examly.springapp.repository.UserRepository;
import com.examly.springapp.service.SkillService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SkillServiceImpl implements SkillService {

    @Autowired
    private SkillRepository skillRepository;

    @Autowired
    private ResumeRepository resumeRepository;

    @Autowired
    private UserRepository userRepository;

    @Override
    public Skill addSkill(Long resumeId, Skill skill, String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Resume resume = resumeRepository.findByIdAndUser(resumeId, user)
                .orElseThrow(() -> new RuntimeException("Resume not found"));

        skill.setResume(resume);

        return skillRepository.save(skill);
    }

    @Override
    public List<Skill> getSkills(Long resumeId, String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Resume resume = resumeRepository.findByIdAndUser(resumeId, user)
                .orElseThrow(() -> new RuntimeException("Resume not found"));

        return skillRepository.findByResume(resume);
    }

    @Override
    public Skill getSkill(Long resumeId, Long skillId, String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Resume resume = resumeRepository.findByIdAndUser(resumeId, user)
                .orElseThrow(() -> new RuntimeException("Resume not found"));

        return skillRepository.findByIdAndResume(skillId, resume)
                .orElseThrow(() -> new RuntimeException("Skill not found"));
    }

    @Override
    public Skill updateSkill(Long resumeId, Long skillId, Skill skill, String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Resume resume = resumeRepository.findByIdAndUser(resumeId, user)
                .orElseThrow(() -> new RuntimeException("Resume not found"));

        Skill existing = skillRepository.findByIdAndResume(skillId, resume)
                .orElseThrow(() -> new RuntimeException("Skill not found"));

        existing.setSkillName(skill.getSkillName());
        existing.setProficiencyLevel(skill.getProficiencyLevel());

        return skillRepository.save(existing);
    }

    @Override
    public void deleteSkill(Long resumeId, Long skillId, String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Resume resume = resumeRepository.findByIdAndUser(resumeId, user)
                .orElseThrow(() -> new RuntimeException("Resume not found"));

        Skill skill = skillRepository.findByIdAndResume(skillId, resume)
                .orElseThrow(() -> new RuntimeException("Skill not found"));

        skillRepository.delete(skill);
    }
}