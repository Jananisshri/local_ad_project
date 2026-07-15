package com.examly.springapp.controller;

import com.examly.springapp.model.Certification;
import com.examly.springapp.service.CertificationService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/resumes/{resumeId}/certifications")
@CrossOrigin(origins = "*")
public class CertificationController {

    @Autowired
    private CertificationService certificationService;

    @PostMapping
    public ResponseEntity<Certification> addCertification(
            @PathVariable Long resumeId,
            @Valid @RequestBody Certification certification,
            Authentication authentication) {

        String email = authentication.getName();

        Certification savedCertification = certificationService.addCertification(
                resumeId,
                certification,
                email
        );

        return ResponseEntity.ok(savedCertification);
    }

    @GetMapping
    public ResponseEntity<List<Certification>> getCertifications(
            @PathVariable Long resumeId,
            Authentication authentication) {

        String email = authentication.getName();

        return ResponseEntity.ok(
                certificationService.getCertifications(resumeId, email)
        );
    }

    @GetMapping("/{certificationId}")
    public ResponseEntity<Certification> getCertification(
            @PathVariable Long resumeId,
            @PathVariable Long certificationId,
            Authentication authentication) {

        String email = authentication.getName();

        return ResponseEntity.ok(
                certificationService.getCertification(
                        resumeId,
                        certificationId,
                        email
                )
        );
    }

    @PutMapping("/{certificationId}")
    public ResponseEntity<Certification> updateCertification(
            @PathVariable Long resumeId,
            @PathVariable Long certificationId,
            @Valid @RequestBody Certification certification,
            Authentication authentication) {

        String email = authentication.getName();

        Certification updatedCertification =
                certificationService.updateCertification(
                        resumeId,
                        certificationId,
                        certification,
                        email
                );

        return ResponseEntity.ok(updatedCertification);
    }

    @DeleteMapping("/{certificationId}")
    public ResponseEntity<String> deleteCertification(
            @PathVariable Long resumeId,
            @PathVariable Long certificationId,
            Authentication authentication) {

        String email = authentication.getName();

        certificationService.deleteCertification(
                resumeId,
                certificationId,
                email
        );

        return ResponseEntity.ok("Certification deleted successfully");
    }
}