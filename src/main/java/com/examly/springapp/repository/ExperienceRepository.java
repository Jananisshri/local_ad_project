package com.examly.springapp.repository;

import com.examly.springapp.model.Experience;
import com.examly.springapp.model.Resume;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ExperienceRepository extends JpaRepository<Experience, Long> {

    List<Experience> findByResume(Resume resume);

    Optional<Experience> findByIdAndResume(Long id, Resume resume);

}