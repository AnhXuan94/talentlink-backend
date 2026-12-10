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

    Optional<Skill> findByName(String name);

    boolean existsByName(String name);

    List<Skill> findByCategory(String category);

    // Tìm kiếm kỹ năng theo tên (cho autocomplete)
    @Query("SELECT s FROM Skill s WHERE LOWER(s.name) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Skill> searchByName(@Param("keyword") String keyword);

    // Lấy tất cả kỹ năng theo danh mục, sắp xếp theo tên
    @Query("SELECT s FROM Skill s WHERE s.category = :category ORDER BY s.name")
    List<Skill> findByCategoryOrdered(@Param("category") String category);
}