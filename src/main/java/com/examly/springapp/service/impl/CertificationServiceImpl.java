package com.examly.springapp.service.impl;

import com.examly.springapp.model.Certification;
import com.examly.springapp.model.Resume;
import com.examly.springapp.model.User;
import com.examly.springapp.repository.CertificationRepository;
import com.examly.springapp.repository.ResumeRepository;
import com.examly.springapp.repository.UserRepository;
import com.examly.springapp.service.CertificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;  

@Service
public class CertificationServiceImpl implements CertificationService {

    @Autowired
    private CertificationRepository certificationRepository;

    @Autowired
    private ResumeRepository resumeRepository;

    @Autowired
    private UserRepository userRepository;

    @Override
    public Certification addCertification(Long resumeId,
                                          Certification certification,
                                          String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Resume resume = resumeRepository.findByIdAndUser(resumeId, user)
                .orElseThrow(() -> new RuntimeException("Resume not found"));

        certification.setResume(resume);

        return certificationRepository.save(certification);
    }

    @Override
    public List<Certification> getCertifications(Long resumeId,
                                                 String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Resume resume = resumeRepository.findByIdAndUser(resumeId, user)
                .orElseThrow(() -> new RuntimeException("Resume not found"));

        return certificationRepository.findByResume(resume);
    }

    @Override
    public Certification getCertification(Long resumeId,
                                          Long certificationId,
                                          String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Resume resume = resumeRepository.findByIdAndUser(resumeId, user)
                .orElseThrow(() -> new RuntimeException("Resume not found"));

        return certificationRepository
                .findByIdAndResume(certificationId, resume)
                .orElseThrow(() -> new RuntimeException("Certification not found"));
    }

    @Override
    public Certification updateCertification(Long resumeId,
                                            Long certificationId,
                                            Certification certification,
                                            String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Resume resume = resumeRepository.findByIdAndUser(resumeId, user)
                .orElseThrow(() -> new RuntimeException("Resume not found"));

        Certification existing = certificationRepository
                .findByIdAndResume(certificationId, resume)
                .orElseThrow(() -> new RuntimeException("Certification not found"));

        existing.setCertificationName(certification.getCertificationName());
        existing.setIssuingOrganization(certification.getIssuingOrganization());
        existing.setIssueDate(certification.getIssueDate());
        existing.setExpiryDate(certification.getExpiryDate());
        existing.setCredentialId(certification.getCredentialId());
        existing.setCredentialUrl(certification.getCredentialUrl());

        return certificationRepository.save(existing);
    }

    @Override
    public void deleteCertification(Long resumeId,
                                    Long certificationId,
                                    String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Resume resume = resumeRepository.findByIdAndUser(resumeId, user)
                .orElseThrow(() -> new RuntimeException("Resume not found"));

        Certification certification = certificationRepository
                .findByIdAndResume(certificationId, resume)
                .orElseThrow(() -> new RuntimeException("Certification not found"));

        certificationRepository.delete(certification);
    }
}