package com.examly.springapp.service;

import com.examly.springapp.model.Skill;

import java.util.List;

public interface SkillService {

    Skill addSkill(Long resumeId, Skill skill, String email);

    List<Skill> getSkills(Long resumeId, String email);

    Skill getSkill(Long resumeId, Long skillId, String email);

    Skill updateSkill(Long resumeId, Long skillId, Skill skill, String email);

    void deleteSkill(Long resumeId, Long skillId, String email);
}