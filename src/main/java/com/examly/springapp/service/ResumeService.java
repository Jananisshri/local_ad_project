package com.examly.springapp.service;

import com.examly.springapp.model.Resume;

import java.util.List;

public interface ResumeService {

    Resume createResume(Resume resume, String email);

    List<Resume> getMyResumes(String email);

    Resume getResume(Long id, String email);

    Resume updateResume(Long id, Resume resume, String email);

    void deleteResume(Long id, String email);

    Resume duplicateResume(Long resumeId,
                       String email);
}