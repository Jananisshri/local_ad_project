    package com.examly.springapp.model;

    import com.examly.springapp.enums.Role;
    import com.fasterxml.jackson.annotation.JsonManagedReference;

    import jakarta.persistence.*;
    import jakarta.validation.constraints.Email;
    import jakarta.validation.constraints.NotBlank;
    import jakarta.validation.constraints.Pattern;
    import lombok.*;

    import java.time.LocalDateTime;
    import java.util.ArrayList;
    import java.util.List;

    @Entity
    @Table(name = "users")
    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public class User {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        @NotBlank(message = "First name is required")
        @Column(nullable = false)
        private String firstName;

        @NotBlank(message = "Last name is required")
        @Column(nullable = false)
        private String lastName;

        @Email(message = "Invalid email address")
        @NotBlank(message = "Email is required")
        @Column(nullable = false, unique = true)
        private String email;

        @NotBlank(message = "Password is required")
        @Column(nullable = false)
        private String password;

        @Pattern(regexp = "^[0-9]{10}$", message = "Phone number must contain exactly 10 digits")
        @Column(nullable = false, unique = true)
        private String phoneNumber;

        @Column(length = 1000)
        private String professionalSummary;

        private String profilePhoto;

        @Enumerated(EnumType.STRING)
        @Column(nullable = false)
        private Role role;

        @Builder.Default
        private Boolean emailVerified = false;

        @Builder.Default
        private Boolean active = true;

        private LocalDateTime createdAt;

        private LocalDateTime updatedAt;

        @OneToMany(
                mappedBy = "user",
                cascade = CascadeType.ALL,
                orphanRemoval = true,
                fetch = FetchType.LAZY
        )
        @JsonManagedReference("user-resume")
        @Builder.Default
        private List<Resume> resumes = new ArrayList<>();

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