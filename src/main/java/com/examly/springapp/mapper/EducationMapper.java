package com.examly.springapp.mapper;

import com.examly.springapp.dto.EducationDTO;
import com.examly.springapp.model.Education;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class EducationMapper {

    @Autowired
    private ModelMapper modelMapper;

    public Education toEntity(EducationDTO dto) {
        return modelMapper.map(dto, Education.class);
    }

    public EducationDTO toDTO(Education education) {
        return modelMapper.map(education, EducationDTO.class);
    }
}