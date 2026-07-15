package com.examly.springapp.controller;

import com.examly.springapp.model.Education;
import com.examly.springapp.service.EducationService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/resumes/{resumeId}/educations")
@CrossOrigin(origins = "*")
public class EducationController {

    @Autowired
    private EducationService educationService;

    @PostMapping
    public ResponseEntity<Education> addEducation(
            @PathVariable Long resumeId,
            @Valid @RequestBody Education education,
            Authentication authentication) {

        String email = authentication.getName();

        Education savedEducation = educationService.addEducation(
                resumeId,
                education,
                email
        );

        return ResponseEntity.ok(savedEducation);
    }

    @GetMapping
    public ResponseEntity<List<Education>> getEducations(
            @PathVariable Long resumeId,
            Authentication authentication) {

        String email = authentication.getName();

        return ResponseEntity.ok(
                educationService.getEducations(resumeId, email)
        );
    }

    @GetMapping("/{educationId}")
    public ResponseEntity<Education> getEducation(
            @PathVariable Long resumeId,
            @PathVariable Long educationId,
            Authentication authentication) {

        String email = authentication.getName();

        return ResponseEntity.ok(
                educationService.getEducation(
                        resumeId,
                        educationId,
                        email
                )
        );
    }

    @PutMapping("/{educationId}")
    public ResponseEntity<Education> updateEducation(
            @PathVariable Long resumeId,
            @PathVariable Long educationId,
            @Valid @RequestBody Education education,
            Authentication authentication) {

        String email = authentication.getName();

        Education updatedEducation = educationService.updateEducation(
                resumeId,
                educationId,
                education,
                email
        );

        return ResponseEntity.ok(updatedEducation);
    }

    @DeleteMapping("/{educationId}")
    public ResponseEntity<String> deleteEducation(
            @PathVariable Long resumeId,
            @PathVariable Long educationId,
            Authentication authentication) {

        String email = authentication.getName();

        educationService.deleteEducation(
                resumeId,
                educationId,
                email
        );

        return ResponseEntity.ok("Education deleted successfully");
    }
}