package com.examly.springapp.mapper;

import com.examly.springapp.dto.ProjectDTO;
import com.examly.springapp.model.Project;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ProjectMapper {

    @Autowired
    private ModelMapper modelMapper;

    public Project toEntity(ProjectDTO dto) {
        return modelMapper.map(dto, Project.class);
    }

    public ProjectDTO toDTO(Project project) {
        return modelMapper.map(project, ProjectDTO.class);
    }
}