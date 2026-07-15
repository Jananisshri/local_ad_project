package com.examly.springapp.dto;

import com.examly.springapp.enums.ResumeStatus;
import lombok.Data;

@Data
public class ResumeDTO {

    private Long id;
    private String title;
    private String summary;
    private ResumeStatus status;

    private Long userId;
    private Long templateId;
}