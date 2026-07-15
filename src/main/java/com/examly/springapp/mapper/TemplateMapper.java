package com.examly.springapp.mapper;

import com.examly.springapp.dto.TemplateDTO;
import com.examly.springapp.model.Template;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class TemplateMapper {

    @Autowired
    private ModelMapper modelMapper;

    public Template toEntity(TemplateDTO dto) {
        return modelMapper.map(dto, Template.class);
    }

    public TemplateDTO toDTO(Template template) {
        return modelMapper.map(template, TemplateDTO.class);
    }
}