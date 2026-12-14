package com.talentlink.talentlinkbackend.repository;

import com.talentlink.talentlinkbackend.entity.Project;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProjectRepository extends JpaRepository<Project, Long> {
    List<Project> findByProfileIdOrderByCreatedAtDesc(Long profileId);
    long countByProfileId(Long profileId);
}