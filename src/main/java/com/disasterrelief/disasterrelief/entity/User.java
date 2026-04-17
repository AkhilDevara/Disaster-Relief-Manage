package com.disasterrelief.disasterrelief.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

@Entity
@Table(name = "users")
@Data
@Builder // Added for easier object creation in AuthService
@NoArgsConstructor // Required by JPA
@AllArgsConstructor // Required by Builder
public class User implements UserDetails { // This 'implements' fixes the lambda error!

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;

    private String name;

    @Column(unique = true, nullable = false)
    private String email;

    private String password;

    private String role; // Roles: Citizen, Officer, Manager, Admin, etc.

    private String status; // Active, Inactive

    @OneToOne(mappedBy = "user", cascade = CascadeType.ALL)
    private Citizen citizen;

    // --- UserDetails Methods (Required for Security to work) ---

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        // This converts your String role into a format Spring Security understands
        return List.of(new SimpleGrantedAuthority(role));
    }

    @Override
    public String getUsername() {
        return email; // We use email as the unique identifier
    }

    @Override
    public String getPassword() {
        return password;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }
}