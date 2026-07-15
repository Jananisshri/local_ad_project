package com.examly.springapp.service.impl;

import com.examly.springapp.model.Project;
import com.examly.springapp.model.Resume;
import com.examly.springapp.model.User;
import com.examly.springapp.repository.ProjectRepository;
import com.examly.springapp.repository.ResumeRepository;
import com.examly.springapp.repository.UserRepository;
import com.examly.springapp.service.ProjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProjectServiceImpl implements ProjectService {

    @Autowired
    private ProjectRepository projectRepository;

    @Autowired
    private ResumeRepository resumeRepository;

    @Autowired
    private UserRepository userRepository;

    @Override
    public Project addProject(Long resumeId, Project project, String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Resume resume = resumeRepository.findByIdAndUser(resumeId, user)
                .orElseThrow(() -> new RuntimeException("Resume not found"));

        project.setResume(resume);

        return projectRepository.save(project);
    }

    @Override
    public List<Project> getProjects(Long resumeId, String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Resume resume = resumeRepository.findByIdAndUser(resumeId, user)
                .orElseThrow(() -> new RuntimeException("Resume not found"));

        return projectRepository.findByResume(resume);
    }

    @Override
    public Project getProject(Long resumeId, Long projectId, String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Resume resume = resumeRepository.findByIdAndUser(resumeId, user)
                .orElseThrow(() -> new RuntimeException("Resume not found"));

        return projectRepository.findByIdAndResume(projectId, resume)
                .orElseThrow(() -> new RuntimeException("Project not found"));
    }

    @Override
    public Project updateProject(Long resumeId, Long projectId,
                                Project project, String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Resume resume = resumeRepository.findByIdAndUser(resumeId, user)
                .orElseThrow(() -> new RuntimeException("Resume not found"));

        Project existing = projectRepository.findByIdAndResume(projectId, resume)
                .orElseThrow(() -> new RuntimeException("Project not found"));

        existing.setProjectTitle(project.getProjectTitle());
        existing.setDescription(project.getDescription());
        existing.setTechnologiesUsed(project.getTechnologiesUsed());
        existing.setProjectLink(project.getProjectLink());
        existing.setGithubLink(project.getGithubLink());

        return projectRepository.save(existing);
    }

    @Override
    public void deleteProject(Long resumeId, Long projectId, String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Resume resume = resumeRepository.findByIdAndUser(resumeId, user)
                .orElseThrow(() -> new RuntimeException("Resume not found"));

        Project project = projectRepository.findByIdAndResume(projectId, resume)
                .orElseThrow(() -> new RuntimeException("Project not found"));

        projectRepository.delete(project);
    }
}