package com.examly.springapp.service.impl;

import com.examly.springapp.dto.*;
import com.examly.springapp.model.Resume;
import com.examly.springapp.service.ResumePreviewService;
import com.examly.springapp.service.ResumeService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.stream.Collectors;

@Service
public class ResumePreviewServiceImpl implements ResumePreviewService {

    @Autowired
    private ResumeService resumeService;

    @Autowired
    private ModelMapper modelMapper;

    @Override
    public ResumePreviewDTO getResumePreview(Long resumeId,
                                             String email) {

        Resume resume = resumeService.getResume(resumeId, email);

        ResumePreviewDTO preview = new ResumePreviewDTO();

        preview.setResume(
                modelMapper.map(resume, ResumeDTO.class));

        preview.setEducations(
                resume.getEducations()
                        .stream()
                        .map(e -> modelMapper.map(e, EducationDTO.class))
                        .collect(Collectors.toList()));

        preview.setExperiences(
                resume.getExperiences()
                        .stream()
                        .map(e -> modelMapper.map(e, ExperienceDTO.class))
                        .collect(Collectors.toList()));

        preview.setSkills(
                resume.getSkills()
                        .stream()
                        .map(s -> modelMapper.map(s, SkillDTO.class))
                        .collect(Collectors.toList()));

        preview.setProjects(
                resume.getProjects()
                        .stream()
                        .map(p -> modelMapper.map(p, ProjectDTO.class))
                        .collect(Collectors.toList()));

        preview.setCertifications(
                resume.getCertifications()
                        .stream()
                        .map(c -> modelMapper.map(c, CertificationDTO.class))
                        .collect(Collectors.toList()));

        return preview;
    }
}