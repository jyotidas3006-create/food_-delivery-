package com.userservice.entity;

import com.userservice.type.AuthProviderType;
import com.userservice.type.RoleType;
import jakarta.persistence.*;
import lombok.*;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;

@Entity
@Table(name = "users")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class User implements UserDetails {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        @Column(name = "full_name")
        private String fullName;

        @Column(name = "email")
        private String email;

        @Column(name = "phone")
        private String phone;

        @Column(name = "password")
        private String password;

        @Enumerated(EnumType.STRING)
        @Column(name = "role")
        private RoleType role;

        @Column(name = "provider_type")
        @Enumerated(EnumType.STRING)
        private AuthProviderType providerType;  // GOOGLE, FACEBOOK, LOCAL

        @Column(name = "provider_id")
        private String providerId;

        @Column(name = "enabled", nullable = false)
        private boolean enabled = true;

        @Column(name = "account_non_locked", nullable = false)
        private boolean accountNonLocked = true;

        @Column(name = "failed_attempts")
        private Integer failedAttempts = 0;

        @Column(name = "created_at")
        private LocalDateTime createdAt;

        @Column(name = "updated_at")
        private LocalDateTime updatedAt;

        // ================= Lifecycle Hooks =================

        @PrePersist
        public void prePersist() {
                createdAt = LocalDateTime.now();
                updatedAt = LocalDateTime.now();
        }

        @PreUpdate
        public void preUpdate() {
                updatedAt = LocalDateTime.now();
        }

        // ================= Spring Security =================

        @Override
        public Collection<? extends GrantedAuthority> getAuthorities() {
                return List.of(() -> role.name());
        }

        @Override
        public String getUsername() {
                return email;
        }

        @Override
        public boolean isAccountNonExpired() {
                return true;
        }

        @Override
        public boolean isAccountNonLocked() {
                return accountNonLocked;
        }

        @Override
        public boolean isCredentialsNonExpired() {
                return true;
        }

        @Override
        public boolean isEnabled() {
                return enabled;
        }

        public AuthProviderType getProviderType() {
                return providerType;
        }
}
