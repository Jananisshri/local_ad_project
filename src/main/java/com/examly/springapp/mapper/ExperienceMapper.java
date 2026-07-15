package com.examly.springapp.mapper;

import com.examly.springapp.dto.ExperienceDTO;
import com.examly.springapp.model.Experience;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ExperienceMapper {

    @Autowired
    private ModelMapper modelMapper;

    public Experience toEntity(ExperienceDTO dto) {
        return modelMapper.map(dto, Experience.class);
    }

    public ExperienceDTO toDTO(Experience experience) {
        return modelMapper.map(experience, ExperienceDTO.class);
    }
}