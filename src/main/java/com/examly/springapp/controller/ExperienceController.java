package com.examly.springapp.controller;

import com.examly.springapp.model.Experience;
import com.examly.springapp.service.ExperienceService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/resumes/{resumeId}/experiences")
@CrossOrigin(origins = "*")
public class ExperienceController {

    @Autowired
    private ExperienceService experienceService;

    @PostMapping
    public ResponseEntity<Experience> addExperience(
            @PathVariable Long resumeId,
            @Valid @RequestBody Experience experience,
            Authentication authentication) {

        String email = authentication.getName();

        Experience savedExperience = experienceService.addExperience(
                resumeId,
                experience,
                email
        );

        return ResponseEntity.ok(savedExperience);
    }

    @GetMapping
    public ResponseEntity<List<Experience>> getExperiences(
            @PathVariable Long resumeId,
            Authentication authentication) {

        String email = authentication.getName();

        return ResponseEntity.ok(
                experienceService.getExperiences(resumeId, email)
        );
    }

    @GetMapping("/{experienceId}")
    public ResponseEntity<Experience> getExperience(
            @PathVariable Long resumeId,
            @PathVariable Long experienceId,
            Authentication authentication) {

        String email = authentication.getName();

        return ResponseEntity.ok(
                experienceService.getExperience(
                        resumeId,
                        experienceId,
                        email
                )
        );
    }

    @PutMapping("/{experienceId}")
    public ResponseEntity<Experience> updateExperience(
            @PathVariable Long resumeId,
            @PathVariable Long experienceId,
            @Valid @RequestBody Experience experience,
            Authentication authentication) {

        String email = authentication.getName();

        Experience updatedExperience = experienceService.updateExperience(
                resumeId,
                experienceId,
                experience,
                email
        );

        return ResponseEntity.ok(updatedExperience);
    }

    @DeleteMapping("/{experienceId}")
    public ResponseEntity<String> deleteExperience(
            @PathVariable Long resumeId,
            @PathVariable Long experienceId,
            Authentication authentication) {

        String email = authentication.getName();

        experienceService.deleteExperience(
                resumeId,
                experienceId,
                email
        );

        return ResponseEntity.ok("Experience deleted successfully");
    }
}