package com.examly.springapp.service;

import java.io.ByteArrayInputStream;

public interface DocxExportService {

    ByteArrayInputStream exportResumeToDocx(Long resumeId);

}