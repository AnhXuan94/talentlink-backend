package com.talentlink.talentlinkbackend.service;

import com.talentlink.talentlinkbackend.dto.RegisterRequest;
import com.talentlink.talentlinkbackend.entity.Profile;
import com.talentlink.talentlinkbackend.entity.User;
import com.talentlink.talentlinkbackend.repository.ProfileRepository;
import com.talentlink.talentlinkbackend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final ProfileRepository profileRepository;
    private final PasswordEncoder passwordEncoder;

    /**
     * Registers a new STUDENT or RECRUITER account and initializes a student profile when applicable.
     */
    @Transactional
    public User register(RegisterRequest request) {
        String username = request.getUsername().trim();
        String email = request.getEmail().trim();
        String fullName = request.getFullName().trim();
        String role = request.getRole().trim().toUpperCase();

        if (!"STUDENT".equals(role) && !"RECRUITER".equals(role)) {
            throw new IllegalArgumentException("Vai trò không hợp lệ");
        }
        if (userRepository.existsByUsername(username)) {
            throw new IllegalArgumentException("Username đã tồn tại");
        }
        if (userRepository.existsByEmail(email)) {
            throw new IllegalArgumentException("Email đã tồn tại");
        }

        User user = User.builder()
                .username(username)
                .password(passwordEncoder.encode(request.getPassword()))
                .email(email)
                .fullName(fullName)
                .role(role)
                .isActive(true)
                .isLocked(false)
                .build();

        user = userRepository.save(user);

        if ("STUDENT".equals(role)) {
            Profile profile = Profile.builder()
                    .user(user)
                    .build();
            profileRepository.save(profile);
        }

        return user;
    }
}
