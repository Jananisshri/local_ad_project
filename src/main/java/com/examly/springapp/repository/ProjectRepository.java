package com.examly.springapp.repository;

import com.examly.springapp.model.Project;
import com.examly.springapp.model.Resume;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProjectRepository extends JpaRepository<Project, Long> {

    List<Project> findByResume(Resume resume);

    Optional<Project> findByIdAndResume(Long id, Resume resume);

}