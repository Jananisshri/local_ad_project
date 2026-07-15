package com.examly.springapp.repository;

import com.examly.springapp.model.Resume;
import com.examly.springapp.model.Skill;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SkillRepository extends JpaRepository<Skill, Long> {

    List<Skill> findByResume(Resume resume);

    Optional<Skill> findByIdAndResume(Long id, Resume resume);

}