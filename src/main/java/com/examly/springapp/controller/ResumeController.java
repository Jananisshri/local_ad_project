package com.examly.springapp.controller;

import com.examly.springapp.model.Resume;
import com.examly.springapp.service.DocxExportService;
import com.examly.springapp.service.PdfExportService;
import com.examly.springapp.service.ResumeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/resumes")
@CrossOrigin(origins = "*")
public class ResumeController {

    @Autowired
    private ResumeService resumeService;

    @Autowired
    private PdfExportService pdfExportService;

    @Autowired
    private DocxExportService docxExportService;

    @PostMapping
    public Resume createResume(@RequestBody Resume resume,
                               Authentication authentication) {

        return resumeService.createResume(
                resume,
                authentication.getName()
        );
    }

    @GetMapping("/my")
    public List<Resume> getMyResumes(Authentication authentication) {

        return resumeService.getMyResumes(
                authentication.getName()
        );
    }

    @GetMapping("/{id}")
    public Resume getResume(@PathVariable Long id,
                            Authentication authentication) {

        return resumeService.getResume(
                id,
                authentication.getName()
        );
    }

    @PutMapping("/{id}")
    public Resume updateResume(@PathVariable Long id,
                               @RequestBody Resume resume,
                               Authentication authentication) {

        return resumeService.updateResume(
                id,
                resume,
                authentication.getName()
        );
    }

    @DeleteMapping("/{id}")
    public String deleteResume(@PathVariable Long id,
                               Authentication authentication) {

        resumeService.deleteResume(
                id,
                authentication.getName()
        );

        return "Resume deleted successfully";
    }

    @GetMapping("/{resumeId}/export/pdf")
    public ResponseEntity<InputStreamResource> exportPdf(
            @PathVariable Long resumeId) {

        InputStreamResource file =
                new InputStreamResource(
                        pdfExportService.exportResumeToPdf(resumeId));

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=Resume.pdf")
                .contentType(MediaType.APPLICATION_PDF)
                .body(file);
    }

    @GetMapping("/{resumeId}/export/docx")
    public ResponseEntity<InputStreamResource> exportDocx(
            @PathVariable Long resumeId) {

        InputStreamResource file =
                new InputStreamResource(
                        docxExportService.exportResumeToDocx(resumeId));

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=Resume.docx")
                .contentType(MediaType.parseMediaType(
                        "application/vnd.openxmlformats-officedocument.wordprocessingml.document"))
                .body(file);
    }

    @PostMapping("/{resumeId}/duplicate")
    public Resume duplicateResume(
            @PathVariable Long resumeId,
            Authentication authentication) {

        return resumeService.duplicateResume(
                resumeId,
                authentication.getName());
    }
}