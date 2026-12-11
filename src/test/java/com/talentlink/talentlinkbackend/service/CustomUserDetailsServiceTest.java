package com.talentlink.talentlinkbackend.service;

import com.talentlink.talentlinkbackend.entity.User;
import com.talentlink.talentlinkbackend.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CustomUserDetailsServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private CustomUserDetailsService customUserDetailsService;

    @Test
    void loadUserByUsername_supportsUsernameWithTrim() {
        User user = User.builder()
                .username("testadmin")
                .email("test@talentlink.com")
                .password("$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVKIUi")
                .fullName("Test Admin")
                .role("ADMIN")
                .isActive(true)
                .isLocked(false)
                .build();

        when(userRepository.findByUsername("testadmin")).thenReturn(Optional.of(user));

        UserDetails details = customUserDetailsService.loadUserByUsername("  testadmin  ");

        assertEquals("testadmin", details.getUsername());
        assertTrue(details.isEnabled());
        assertTrue(details.isAccountNonLocked());
        assertTrue(details.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN")));
    }

    @Test
    void loadUserByUsername_supportsEmailLogin() {
        User user = User.builder()
                .username("student01")
                .email("student01@example.com")
                .password("$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVKIUi")
                .fullName("Student 01")
                .role("STUDENT")
                .isActive(true)
                .isLocked(false)
                .build();

        when(userRepository.findByUsername("student01@example.com")).thenReturn(Optional.empty());
        when(userRepository.findByEmail("student01@example.com")).thenReturn(Optional.of(user));

        UserDetails details = customUserDetailsService.loadUserByUsername("student01@example.com");

        assertEquals("student01", details.getUsername());
        assertTrue(details.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_STUDENT")));
    }

    @Test
    void loadUserByUsername_throwsWhenBlankOrMissing() {
        assertThrows(UsernameNotFoundException.class,
                () -> customUserDetailsService.loadUserByUsername("   "));
        when(userRepository.findByUsername("unknown")).thenReturn(Optional.empty());
        when(userRepository.findByEmail("unknown")).thenReturn(Optional.empty());
        assertThrows(UsernameNotFoundException.class,
                () -> customUserDetailsService.loadUserByUsername("unknown"));
    }
}
