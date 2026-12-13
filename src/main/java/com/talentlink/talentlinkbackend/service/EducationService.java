package com.talentlink.talentlinkbackend.service;

import com.talentlink.talentlinkbackend.dto.EducationRequest;
import com.talentlink.talentlinkbackend.entity.Education;
import com.talentlink.talentlinkbackend.entity.Profile;
import com.talentlink.talentlinkbackend.exceptions.CustomAccessDeniedException;
import com.talentlink.talentlinkbackend.exceptions.ResourceNotFoundException;
import com.talentlink.talentlinkbackend.repository.EducationRepository;
import com.talentlink.talentlinkbackend.repository.ProfileRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EducationService {

    private final EducationRepository educationRepository;
    private final ProfileRepository profileRepository;

    public List<Education> getEducations(Long profileId) {
        return educationRepository.findByProfileIdOrderByStartDateDesc(profileId);
    }

    @Transactional
    public Education saveOrUpdate(EducationRequest request, Profile profile) {
        // Validate: ngày bắt đầu không sau ngày kết thúc
        if (request.getStartDate() != null && request.getEndDate() != null
                && request.getStartDate().isAfter(request.getEndDate())) {
            throw new ResourceNotFoundException("Ngày bắt đầu không được sau ngày kết thúc");
        }

        Education education;
        if (request.getId() != null) {
            // SỬA: kiểm tra sở hữu
            education = educationRepository.findById(request.getId())
                    .orElseThrow(() -> new ResourceNotFoundException("Học vấn không tồn tại"));
            // Chặn 403 nếu không phải của mình
            if (!education.getProfile().getId().equals(profile.getId())) {
                throw new CustomAccessDeniedException("Bạn không có quyền sửa học vấn của người khác");
            }
        } else {
            // THÊM mới
            education = new Education();
            education.setProfile(profile);
        }

        education.setSchoolName(request.getSchoolName());
        education.setDegree(request.getDegree());
        education.setMajor(request.getMajor());
        education.setStartDate(request.getStartDate());
        education.setEndDate(request.getEndDate());
        education.setGpa(request.getGpa());
        education.setDescription(request.getDescription());

        return educationRepository.save(education);
    }

    @Transactional
    public void delete(Long id, Profile profile) {
        Education education = educationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Học vấn không tồn tại"));
        // Chặn 403 nếu không phải của mình
        if (!education.getProfile().getId().equals(profile.getId())) {
            throw new CustomAccessDeniedException("Bạn không có quyền xoá học vấn của người khác");
        }
        educationRepository.delete(education);
    }
}