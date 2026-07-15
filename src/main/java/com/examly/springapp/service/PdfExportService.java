package com.examly.springapp.service;

import java.io.ByteArrayInputStream;

public interface PdfExportService {

    ByteArrayInputStream exportResumeToPdf(Long resumeId);

}