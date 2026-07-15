package com.examly.springapp.service.impl;

import com.examly.springapp.model.Template;
import com.examly.springapp.repository.TemplateRepository;
import com.examly.springapp.service.TemplateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TemplateServiceImpl implements TemplateService {

    @Autowired
    private TemplateRepository templateRepository;

    @Override
    public Template saveTemplate(Template template) {
        return templateRepository.save(template);
    }

    @Override
    public List<Template> getAllTemplates() {
        return templateRepository.findAll();
    }

    @Override
    public Optional<Template> getTemplateById(Long id) {
        return templateRepository.findById(id);
    }

    @Override
    public Template updateTemplate(Long id, Template template) {
        template.setId(id);
        return templateRepository.save(template);
    }

    @Override
    public void deleteTemplate(Long id) {
        templateRepository.deleteById(id);
    }
}