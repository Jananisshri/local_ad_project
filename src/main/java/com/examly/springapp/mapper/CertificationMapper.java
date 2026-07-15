package com.examly.springapp.mapper;

import com.examly.springapp.dto.CertificationDTO;
import com.examly.springapp.model.Certification;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class CertificationMapper {

    @Autowired
    private ModelMapper modelMapper;

    public Certification toEntity(CertificationDTO dto) {
        return modelMapper.map(dto, Certification.class);
    }

    public CertificationDTO toDTO(Certification certification) {
        return modelMapper.map(certification, CertificationDTO.class);
    }
}