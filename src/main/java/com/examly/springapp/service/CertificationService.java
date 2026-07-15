package com.examly.springapp.service;

import com.examly.springapp.model.Certification;

import java.util.List;

public interface CertificationService {

    Certification addCertification(Long resumeId, Certification certification, String email);

    List<Certification> getCertifications(Long resumeId, String email);

    Certification getCertification(Long resumeId, Long certificationId, String email);

    Certification updateCertification(Long resumeId, Long certificationId,
                                      Certification certification, String email);

    void deleteCertification(Long resumeId, Long certificationId, String email);
}