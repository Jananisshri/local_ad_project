package com.examly.springapp.controller;

import com.examly.springapp.model.Skill;
import com.examly.springapp.service.SkillService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/resumes/{resumeId}/skills")
@CrossOrigin(origins = "*")
public class SkillController {

    @Autowired
    private SkillService skillService;

    @PostMapping
    public ResponseEntity<Skill> addSkill(
            @PathVariable Long resumeId,
            @Valid @RequestBody Skill skill,
            Authentication authentication) {

        String email = authentication.getName();

        Skill savedSkill = skillService.addSkill(resumeId, skill, email);

        return ResponseEntity.ok(savedSkill);
    }

    @GetMapping
    public ResponseEntity<List<Skill>> getSkills(
            @PathVariable Long resumeId,
            Authentication authentication) {

        String email = authentication.getName();

        return ResponseEntity.ok(skillService.getSkills(resumeId, email));
    }

    @GetMapping("/{skillId}")
    public ResponseEntity<Skill> getSkill(
            @PathVariable Long resumeId,
            @PathVariable Long skillId,
            Authentication authentication) {

        String email = authentication.getName();

        return ResponseEntity.ok(
                skillService.getSkill(resumeId, skillId, email)
        );
    }

    @PutMapping("/{skillId}")
    public ResponseEntity<Skill> updateSkill(
            @PathVariable Long resumeId,
            @PathVariable Long skillId,
            @Valid @RequestBody Skill skill,
            Authentication authentication) {

        String email = authentication.getName();

        Skill updatedSkill = skillService.updateSkill(
                resumeId,
                skillId,
                skill,
                email
        );

        return ResponseEntity.ok(updatedSkill);
    }

    @DeleteMapping("/{skillId}")
    public ResponseEntity<String> deleteSkill(
            @PathVariable Long resumeId,
            @PathVariable Long skillId,
            Authentication authentication) {

        String email = authentication.getName();

        skillService.deleteSkill(resumeId, skillId, email);

        return ResponseEntity.ok("Skill deleted successfully");
    }
}