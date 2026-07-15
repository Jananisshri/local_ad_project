package com.examly.springapp.service;

import com.examly.springapp.dto.ResumePreviewDTO;

public interface ResumePreviewService {

    ResumePreviewDTO getResumePreview(Long resumeId,
                                      String email);

}