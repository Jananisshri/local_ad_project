package com.examly.springapp.service.impl;

import com.examly.springapp.model.*;
import com.examly.springapp.repository.ResumeRepository;
import com.examly.springapp.service.DocxExportService;

import org.apache.poi.xwpf.usermodel.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

@Service
public class DocxExportServiceImpl implements DocxExportService {

    @Autowired
    private ResumeRepository resumeRepository;

    @Override
    public ByteArrayInputStream exportResumeToDocx(Long resumeId) {

        Resume resume = resumeRepository.findById(resumeId)
                .orElseThrow(() -> new RuntimeException("Resume not found"));

        try {

            XWPFDocument document = new XWPFDocument();

            // -------------------------
            // Title
            // -------------------------

            XWPFParagraph title = document.createParagraph();
            title.setAlignment(ParagraphAlignment.CENTER);

            XWPFRun titleRun = title.createRun();
            titleRun.setBold(true);
            titleRun.setFontSize(20);
            titleRun.setText("Resume");

            // -------------------------
            // User Details
            // -------------------------

            User user = resume.getUser();

            addHeading(document, "Personal Information");

            addLine(document, "Name : " +
                    user.getFirstName() + " " + user.getLastName());

            addLine(document, "Email : " + user.getEmail());

            addLine(document, "Phone : " + user.getPhoneNumber());

            addLine(document, "Summary :");

            addLine(document, user.getProfessionalSummary());

            // -------------------------
            // Education
            // -------------------------

            addHeading(document, "Education");

            for (Education education : resume.getEducations()) {

                addLine(document,
                        education.getDegree()
                                + " - "
                                + education.getInstitution());

                addLine(document,
                        education.getStartYear()
                                + " - "
                                + education.getEndYear());

                addEmpty(document);
            }

            // -------------------------
            // Experience
            // -------------------------

            addHeading(document, "Experience");

            for (Experience experience : resume.getExperiences()) {

                addLine(document,
                        experience.getJobTitle()
                                + " @ "
                                + experience.getCompanyName());

                addLine(document,
                        experience.getStartDate()
                                + " - "
                                + experience.getEndDate());

                addLine(document,
                        experience.getDescription());

                addEmpty(document);
            }

            // -------------------------
            // Skills
            // -------------------------

            addHeading(document, "Skills");

            for (Skill skill : resume.getSkills()) {

                addLine(document,
                        skill.getSkillName()
                                + " ("
                                + skill.getProficiencyLevel()
                                + ")");
            }

            // -------------------------
            // Projects
            // -------------------------

            addHeading(document, "Projects");

            for (Project project : resume.getProjects()) {

                addLine(document,
                        project.getProjectTitle());

                addLine(document,
                        project.getDescription());

                addLine(document,
                        project.getTechnologiesUsed());

                addEmpty(document);
            }

            // -------------------------
            // Certifications
            // -------------------------

            addHeading(document, "Certifications");

            for (Certification certification : resume.getCertifications()) {

                addLine(document,
                        certification.getCertificationName());

                addLine(document,
                        certification.getIssuingOrganization());

                addEmpty(document);
            }

            ByteArrayOutputStream out =
                    new ByteArrayOutputStream();

            document.write(out);

            document.close();

            return new ByteArrayInputStream(out.toByteArray());

        } catch (Exception e) {

            throw new RuntimeException("Error generating DOCX", e);

        }

    }

    private void addHeading(XWPFDocument document,
                            String text) {

        XWPFParagraph paragraph =
                document.createParagraph();

        XWPFRun run =
                paragraph.createRun();

        run.setBold(true);
        run.setFontSize(16);
        run.setText(text);

    }

    private void addLine(XWPFDocument document,
                         String text) {

        XWPFParagraph paragraph =
                document.createParagraph();

        XWPFRun run =
                paragraph.createRun();

        run.setFontSize(12);
        run.setText(text);

    }

    private void addEmpty(XWPFDocument document) {

        document.createParagraph();

    }

}