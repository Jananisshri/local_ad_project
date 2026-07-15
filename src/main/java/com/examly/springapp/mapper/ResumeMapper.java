package com.examly.springapp.mapper;

import com.examly.springapp.dto.ResumeDTO;
import com.examly.springapp.model.Resume;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ResumeMapper {

    @Autowired
    private ModelMapper modelMapper;

    public Resume toEntity(ResumeDTO dto) {
        return modelMapper.map(dto, Resume.class);
    }

    public ResumeDTO toDTO(Resume resume) {
        return modelMapper.map(resume, ResumeDTO.class);
    }
}