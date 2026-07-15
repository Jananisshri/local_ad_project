package com.examly.springapp.mapper;

import com.examly.springapp.dto.SkillDTO;
import com.examly.springapp.model.Skill;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class SkillMapper {

    @Autowired
    private ModelMapper modelMapper;

    public Skill toEntity(SkillDTO dto) {
        return modelMapper.map(dto, Skill.class);
    }

    public SkillDTO toDTO(Skill skill) {
        return modelMapper.map(skill, SkillDTO.class);
    }
}