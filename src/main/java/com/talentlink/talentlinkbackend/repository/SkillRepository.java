package com.talentlink.talentlinkbackend.repository;

import com.talentlink.talentlinkbackend.entity.Skill;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SkillRepository extends JpaRepository<Skill, Long> {

    // Tìm theo tên KHÔNG PHÂN BIỆT hoa thường
    @Query("SELECT s FROM Skill s WHERE LOWER(s.name) = LOWER(:name)")
    Optional<Skill> findByNameIgnoreCase(@Param("name") String name);

    // Kiểm tra trùng tên (không phân biệt hoa thường), loại trừ id hiện tại (khi sửa)
    @Query("SELECT COUNT(s) FROM Skill s WHERE LOWER(s.name) = LOWER(:name) AND s.id <> :id")
    long countByNameIgnoreCaseExcludingId(@Param("name") String name, @Param("id") Long id);

    // Lấy tất cả, sắp xếp theo nhóm rồi tên
    List<Skill> findAllByOrderByCategoryAscNameAsc();

    // Lấy kỹ năng đang hiển thị (cho dropdown sinh viên)
    List<Skill> findByIsActiveTrueOrderByCategoryAscNameAsc();

    // Tìm kiếm theo tên (cho autocomplete) - KHÔNG PHÂN BIỆT HOA THƯỜNG
    @Query("SELECT s FROM Skill s WHERE LOWER(s.name) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Skill> searchByName(@Param("keyword") String keyword);
}