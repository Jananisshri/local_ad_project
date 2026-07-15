package com.examly.springapp.service.impl;

import com.examly.springapp.model.*;
import com.examly.springapp.repository.ResumeRepository;
import com.examly.springapp.service.PdfExportService;

import com.lowagie.text.*;
import com.lowagie.text.pdf.PdfWriter;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

@Service
public class PdfExportServiceImpl implements PdfExportService {

    @Autowired
    private ResumeRepository resumeRepository;

    @Override
    public ByteArrayInputStream exportResumeToPdf(Long resumeId) {

        Resume resume = resumeRepository.findById(resumeId)
                .orElseThrow(() -> new RuntimeException("Resume not found"));

        Document document = new Document();

        ByteArrayOutputStream out = new ByteArrayOutputStream();

        try {

            PdfWriter.getInstance(document, out);

            document.open();

            Font titleFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 20);
            Font headingFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 16);
            Font normalFont = FontFactory.getFont(FontFactory.HELVETICA, 12);

            // ------------------------
            // User Details
            // ------------------------

            document.add(new Paragraph("Resume", titleFont));
            document.add(new Paragraph(" "));

            User user = resume.getUser();

            document.add(new Paragraph(
                    user.getFirstName() + " " + user.getLastName(),
                    headingFont));

            document.add(new Paragraph(user.getEmail(), normalFont));
            document.add(new Paragraph(user.getPhoneNumber(), normalFont));

            document.add(new Paragraph(" "));
            document.add(new Paragraph("Professional Summary", headingFont));
            document.add(new Paragraph(user.getProfessionalSummary(), normalFont));

            document.add(new Paragraph(" "));

            // ------------------------
            // Education
            // ------------------------

            document.add(new Paragraph("Education", headingFont));

            for (Education education : resume.getEducations()) {

                document.add(new Paragraph(
                        education.getDegree() +
                        " - " +
                        education.getInstitution(),
                        normalFont));

                document.add(new Paragraph(
                        education.getStartYear()
                                + " - "
                                + education.getEndYear(),
                        normalFont));

                document.add(new Paragraph(" "));
            }

            // ------------------------
            // Experience
            // ------------------------

            document.add(new Paragraph("Experience", headingFont));

            for (Experience experience : resume.getExperiences()) {

                document.add(new Paragraph(
                        experience.getJobTitle() +
                        " @ " +
                        experience.getCompanyName(),
                        normalFont));

                document.add(new Paragraph(
                        experience.getStartDate()
                                + " - "
                                + experience.getEndDate(),
                        normalFont));

                document.add(new Paragraph(experience.getDescription()));

                document.add(new Paragraph(" "));
            }

            // ------------------------
            // Skills
            // ------------------------

            document.add(new Paragraph("Skills", headingFont));

            for (Skill skill : resume.getSkills()) {

                document.add(new Paragraph(
                        skill.getSkillName()
                                + " ("
                                + skill.getProficiencyLevel()
                                + ")",
                        normalFont));
            }

            document.add(new Paragraph(" "));

            // ------------------------
            // Projects
            // ------------------------

            document.add(new Paragraph("Projects", headingFont));

            for (Project project : resume.getProjects()) {

                document.add(new Paragraph(
                        project.getProjectTitle(),
                        normalFont));

                document.add(new Paragraph(
                        project.getDescription(),
                        normalFont));

                document.add(new Paragraph(
                        project.getTechnologiesUsed(),
                        normalFont));

                document.add(new Paragraph(" "));
            }

            // ------------------------
            // Certifications
            // ------------------------

            document.add(new Paragraph("Certifications", headingFont));

            for (Certification certification : resume.getCertifications()) {

                document.add(new Paragraph(
                        certification.getCertificationName(),
                        normalFont));

                document.add(new Paragraph(
                        certification.getIssuingOrganization(),
                        normalFont));

                document.add(new Paragraph(" "));
            }

            document.close();

        } catch (Exception e) {

            throw new RuntimeException("Error generating PDF", e);

        }

        return new ByteArrayInputStream(out.toByteArray());

    }

}