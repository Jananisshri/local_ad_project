package com.examly.springapp.dto;

import lombok.Data;

@Data
public class CertificationDTO {

    private Long id;
    private String certificationName;
    private String issuingOrganization;
    private String issueDate;
    private String expiryDate;
    private String credentialId;
    private String credentialUrl;
}