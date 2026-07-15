package com.examly.springapp.repository;

import com.examly.springapp.model.Certification;
import com.examly.springapp.model.Resume;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CertificationRepository extends JpaRepository<Certification, Long> {

    List<Certification> findByResume(Resume resume);

    Optional<Certification> findByIdAndResume(Long id, Resume resume);

}