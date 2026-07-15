package com.examly.springapp.controller;

import com.examly.springapp.model.Template;
import com.examly.springapp.service.TemplateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/templates")
@CrossOrigin(origins = "*")
public class TemplateController {

    @Autowired
    private TemplateService templateService;

    @PostMapping
    public Template createTemplate(@RequestBody Template template) {
        return templateService.saveTemplate(template);
    }

    @GetMapping
    public List<Template> getAllTemplates() {
        return templateService.getAllTemplates();
    }

    @GetMapping("/{id}")
    public Optional<Template> getTemplateById(@PathVariable Long id) {
        return templateService.getTemplateById(id);
    }

    @PutMapping("/{id}")
    public Template updateTemplate(@PathVariable Long id, @RequestBody Template template) {
        return templateService.updateTemplate(id, template);
    }

    @DeleteMapping("/{id}")
    public String deleteTemplate(@PathVariable Long id) {
        templateService.deleteTemplate(id);
        return "Template deleted successfully";
    }
}