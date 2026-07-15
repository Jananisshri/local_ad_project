package com.examly.springapp.controller;

import com.examly.springapp.model.Project;
import com.examly.springapp.service.ProjectService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/resumes/{resumeId}/projects")
@CrossOrigin(origins = "*")
public class ProjectController {

    @Autowired
    private ProjectService projectService;

    @PostMapping
    public ResponseEntity<Project> addProject(
            @PathVariable Long resumeId,
            @Valid @RequestBody Project project,
            Authentication authentication) {

        String email = authentication.getName();

        Project savedProject = projectService.addProject(
                resumeId,
                project,
                email
        );

        return ResponseEntity.ok(savedProject);
    }

    @GetMapping
    public ResponseEntity<List<Project>> getProjects(
            @PathVariable Long resumeId,
            Authentication authentication) {

        String email = authentication.getName();

        return ResponseEntity.ok(
                projectService.getProjects(resumeId, email)
        );
    }

    @GetMapping("/{projectId}")
    public ResponseEntity<Project> getProject(
            @PathVariable Long resumeId,
            @PathVariable Long projectId,
            Authentication authentication) {

        String email = authentication.getName();

        return ResponseEntity.ok(
                projectService.getProject(
                        resumeId,
                        projectId,
                        email
                )
        );
    }

    @PutMapping("/{projectId}")
    public ResponseEntity<Project> updateProject(
            @PathVariable Long resumeId,
            @PathVariable Long projectId,
            @Valid @RequestBody Project project,
            Authentication authentication) {

        String email = authentication.getName();

        Project updatedProject = projectService.updateProject(
                resumeId,
                projectId,
                project,
                email
        );

        return ResponseEntity.ok(updatedProject);
    }

    @DeleteMapping("/{projectId}")
    public ResponseEntity<String> deleteProject(
            @PathVariable Long resumeId,
            @PathVariable Long projectId,
            Authentication authentication) {

        String email = authentication.getName();

        projectService.deleteProject(
                resumeId,
                projectId,
                email
        );

        return ResponseEntity.ok("Project deleted successfully");
    }
}