package com.examly.springapp.service;

import com.examly.springapp.model.Project;

import java.util.List;

public interface ProjectService {

    Project addProject(Long resumeId, Project project, String email);

    List<Project> getProjects(Long resumeId, String email);

    Project getProject(Long resumeId, Long projectId, String email);

    Project updateProject(Long resumeId, Long projectId, Project project, String email);

    void deleteProject(Long resumeId, Long projectId, String email);
}