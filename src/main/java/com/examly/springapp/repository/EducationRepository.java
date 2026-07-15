package com.examly.springapp.repository;

import com.examly.springapp.model.Education;
import com.examly.springapp.model.Resume;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EducationRepository extends JpaRepository<Education, Long> {

    List<Education> findByResume(Resume resume);

    Optional<Education> findByIdAndResume(Long id, Resume resume);

}