package com.userservice.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Entity
@Getter
@Setter
@Table(name="users")
public class User {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)  // MySQL Auto Increment
        private Long id;

        @Column(name = "full_name")
        private String fullName;

        @Column( name = "email")
        private String email;

        @Column( name = "password")
        private String password;

        @Column( name = "role")
        private String role;   // ROLE_USER, ROLE_ADMIN

        @Column(name = "provider")
        private String provider;  // GOOGLE, FACEBOOK, LOCAL

        @Column(name = "provider_id")
        private String providerId;


        @Column(nullable = false)
        private Boolean enabled = true;

        @Column(name = "account_non_locked", nullable = false)
        private Boolean accountNonLocked = true;

        @Column(name = "failed_attempts")
        private Integer failedAttempts = 0;

        @Column(name = "created_at", updatable = false)
        private LocalDateTime createdAt;

        @Column(name = "updated_at")
        private LocalDateTime updatedAt;

//        // One user can have multiple tokens (multi-device login)
//        @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
//        private List<com.fooddelivery.userservice.entity.UserToken> tokens;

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


