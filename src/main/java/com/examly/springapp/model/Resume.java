    package com.examly.springapp.model;

    import com.examly.springapp.enums.ResumeStatus;
    import com.fasterxml.jackson.annotation.JsonBackReference;
    import com.fasterxml.jackson.annotation.JsonManagedReference;
    import jakarta.persistence.*;
    import jakarta.validation.constraints.NotBlank;
    import lombok.*;

    import java.time.LocalDateTime;
    import java.util.ArrayList;
    import java.util.List;

    @Entity
    @Table(name = "resumes")
    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public class Resume {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        @NotBlank(message = "Resume title is required")
        @Column(nullable = false)
        private String title;

        @Column(length = 2000)
        private String summary;

        @Enumerated(EnumType.STRING)
        @Builder.Default
        private ResumeStatus status = ResumeStatus.DRAFT;

        private LocalDateTime createdAt;

        private LocalDateTime updatedAt;

        @ManyToOne(fetch = FetchType.LAZY)
        @JoinColumn(name = "user_id")
        @JsonBackReference("user-resume")
        private User user;

        @ManyToOne(fetch = FetchType.LAZY)
        @JoinColumn(name = "template_id")
        private Template template;

        @OneToMany(
                mappedBy = "resume",
                cascade = CascadeType.ALL,
                orphanRemoval = true
        )
        @JsonManagedReference("resume-education")
        @Builder.Default
        private List<Education> educations = new ArrayList<>();

        @OneToMany(
                mappedBy = "resume",
                cascade = CascadeType.ALL,
                orphanRemoval = true
        )
        @JsonManagedReference("resume-experience")
        @Builder.Default
        private List<Experience> experiences = new ArrayList<>();

        @OneToMany(
                mappedBy = "resume",
                cascade = CascadeType.ALL,
                orphanRemoval = true
        )
        @JsonManagedReference("resume-skill")
        @Builder.Default
        private List<Skill> skills = new ArrayList<>();

        @OneToMany(
                mappedBy = "resume",
                cascade = CascadeType.ALL,
                orphanRemoval = true
        )
        @JsonManagedReference("resume-project")
        @Builder.Default
        private List<Project> projects = new ArrayList<>();

        @OneToMany(
                mappedBy = "resume",
                cascade = CascadeType.ALL,
                orphanRemoval = true
        )
        @JsonManagedReference("resume-certification")
        @Builder.Default
        private List<Certification> certifications = new ArrayList<>();

        @PrePersist
        public void prePersist() {
            createdAt = LocalDateTime.now();
            updatedAt = LocalDateTime.now();
        }

        @PreUpdate
        public void preUpdate() {
            updatedAt = LocalDateTime.now();
        }
    }