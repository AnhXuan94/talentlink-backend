package com.talentlink.talentlinkbackend.service;

import com.talentlink.talentlinkbackend.dto.PartnerUserRequest;
import com.talentlink.talentlinkbackend.entity.Company;
import com.talentlink.talentlinkbackend.entity.User;
import com.talentlink.talentlinkbackend.repository.CompanyRepository;
import com.talentlink.talentlinkbackend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AdminUserService {

    private final UserRepository userRepository;
    private final CompanyRepository companyRepository;
    private final PasswordEncoder passwordEncoder;

    // Lấy danh sách users với phân trang, tìm kiếm và lọc
    public Page<User> getUsers(String keyword, String role, Boolean isActive, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("id").descending());

        if (keyword != null && !keyword.trim().isEmpty() && role != null && !role.isEmpty()) {
            return userRepository.searchByKeywordAndRole(keyword.trim(), role, pageable);
        } else if (keyword != null && !keyword.trim().isEmpty()) {
            return userRepository.searchByKeyword(keyword.trim(), pageable);
        } else if (role != null && !role.isEmpty()) {
            return userRepository.findByRole(role, pageable);
        } else {
            return userRepository.findAll(pageable);
        }
    }

    // Tạo tài khoản đối tác (RECRUITER + Company)
    @Transactional
    public User createPartnerUser(PartnerUserRequest request) {
        // Kiểm tra username trùng
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new RuntimeException("Username đã tồn tại");
        }

        // Kiểm tra email trùng
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email đã tồn tại");
        }

        // Tạo user
        User user = User.builder()
                .username(request.getUsername())
                .password(passwordEncoder.encode(request.getPassword()))
                .email(request.getEmail())
                .fullName(request.getFullName())
                .role("RECRUITER")
                .isActive(true)
                .isLocked(false)
                .build();

        user = userRepository.save(user);

        // Tạo công ty
        Company company = Company.builder()
                .name(request.getCompanyName())
                .description("Công ty của " + request.getFullName())
                .build();
        companyRepository.save(company);

        return user;
    }

    // Khóa/mở khóa tài khoản
    @Transactional
    public User toggleUserLock(Long userId, Long currentAdminId) {
        // Admin không được tự khóa mình
        if (userId.equals(currentAdminId)) {
            throw new RuntimeException("Admin không thể tự khóa tài khoản của mình");
        }

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy user"));

        // Đảo trạng thái khóa
        user.setIsLocked(!user.getIsLocked());
        return userRepository.save(user);
    }

    // Xóa tài khoản (soft delete - set is_active = false)
    @Transactional
    public User toggleUserActive(Long userId, Long currentAdminId) {
        if (userId.equals(currentAdminId)) {
            throw new RuntimeException("Admin không thể tự vô hiệu hóa tài khoản của mình");
        }

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy user"));

        user.setIsActive(!user.getIsActive());
        return userRepository.save(user);
    }
}