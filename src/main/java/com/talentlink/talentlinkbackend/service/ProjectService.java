package com.talentlink.talentlinkbackend.service;

import com.talentlink.talentlinkbackend.dto.ProjectRequest;
import com.talentlink.talentlinkbackend.entity.Profile;
import com.talentlink.talentlinkbackend.entity.Project;
import com.talentlink.talentlinkbackend.exceptions.CustomAccessDeniedException;
import com.talentlink.talentlinkbackend.exceptions.ResourceNotFoundException;
import com.talentlink.talentlinkbackend.repository.ProjectRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProjectService {

    private static final int MAX_PROJECTS = 20;

    private final ProjectRepository projectRepository;

    public List<Project> getProjects(Long profileId) {
        return projectRepository.findByProfileIdOrderByCreatedAtDesc(profileId);
    }

    @Transactional
    public Project saveOrUpdate(ProjectRequest request, Profile profile) {
        Project project;

        if (request.getId() != null) {
            // SỬA: kiểm tra sở hữu
            project = projectRepository.findById(request.getId())
                    .orElseThrow(() -> new ResourceNotFoundException("Dự án không tồn tại"));
            if (!project.getProfile().getId().equals(profile.getId())) {
                throw new CustomAccessDeniedException("Bạn không có quyền sửa dự án của người khác");
            }
        } else {
            // THÊM mới: kiểm tra giới hạn 20
            long count = projectRepository.countByProfileId(profile.getId());
            if (count >= MAX_PROJECTS) {
                throw new ResourceNotFoundException("Mỗi hồ sơ chỉ được tối đa " + MAX_PROJECTS + " dự án");
            }
            project = new Project();
            project.setProfile(profile);
        }

        project.setName(request.getName().trim());
        project.setRole(request.getRole());
        project.setTechnologies(request.getTechnologies());
        project.setGithubUrl(request.getGithubUrl().trim());
        // Link demo rỗng -> lưu null
        project.setDemoUrl((request.getDemoUrl() == null || request.getDemoUrl().trim().isEmpty())
                ? null : request.getDemoUrl().trim());
        project.setDescription(request.getDescription());

        return projectRepository.save(project);
    }

    @Transactional
    public void delete(Long id, Profile profile) {
        Project project = projectRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Dự án không tồn tại"));
        if (!project.getProfile().getId().equals(profile.getId())) {
            throw new CustomAccessDeniedException("Bạn không có quyền xoá dự án của người khác");
        }
        projectRepository.delete(project);
    }
}