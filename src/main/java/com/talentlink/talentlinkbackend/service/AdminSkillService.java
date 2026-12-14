package com.talentlink.talentlinkbackend.service;

import com.talentlink.talentlinkbackend.dto.SkillRequest;
import com.talentlink.talentlinkbackend.entity.Skill;
import com.talentlink.talentlinkbackend.repository.ProfileSkillRepository;
import com.talentlink.talentlinkbackend.repository.SkillRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.BindingResult;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AdminSkillService {

    private final SkillRepository skillRepository;
    private final ProfileSkillRepository profileSkillRepository;

    public List<Skill> getAllSkills() {
        return skillRepository.findAllByOrderByCategoryAscNameAsc();
    }

    /**
     * Validator tự viết: kiểm tra tên trùng (không phân biệt hoa thường).
     */
    public void validate(SkillRequest request, BindingResult bindingResult) {
        if (request.getName() == null || request.getName().trim().isEmpty()) {
            return; // Bean Validation sẽ lo
        }

        String name = request.getName().trim();

        if (request.getId() != null) {
            // SỬA: kiểm tra trùng với kỹ năng KHÁC
            long count = skillRepository.countByNameIgnoreCaseExcludingId(name, request.getId());
            if (count > 0) {
                bindingResult.rejectValue("name", "duplicate",
                        "Tên kỹ năng đã tồn tại (không phân biệt hoa thường)");
            }
        } else {
            // THÊM: kiểm tra trùng bất kỳ
            if (skillRepository.findByNameIgnoreCase(name).isPresent()) {
                bindingResult.rejectValue("name", "duplicate",
                        "Tên kỹ năng đã tồn tại (không phân biệt hoa thường)");
            }
        }
    }

    @Transactional
    public Skill saveOrUpdate(SkillRequest request) {
        Skill skill;
        if (request.getId() != null) {
            skill = skillRepository.findById(request.getId())
                    .orElseThrow(() -> new RuntimeException("Kỹ năng không tồn tại"));
        } else {
            skill = new Skill();
            skill.setIsActive(true);
        }
        skill.setName(request.getName().trim());
        skill.setCategory(request.getCategory());
        return skillRepository.save(skill);
    }

    /**
     * Ẩn/hiện kỹ năng (toggle is_active).
     */
    @Transactional
    public Skill toggleActive(Long id) {
        Skill skill = skillRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Kỹ năng không tồn tại"));
        skill.setIsActive(!skill.getIsActive());
        return skillRepository.save(skill);
    }

    /**
     * Xoá kỹ năng - CHỈ xoá được nếu chưa có sinh viên dùng.
     */
    @Transactional
    public void delete(Long id) {
        Skill skill = skillRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Kỹ năng không tồn tại"));

        long usageCount = profileSkillRepository.countBySkillId(id);
        if (usageCount > 0) {
            throw new RuntimeException("Kỹ năng '" + skill.getName()
                    + "' đã có " + usageCount + " sinh viên sử dụng. "
                    + "Không thể xoá, vui lòng ẨN thay vì xoá.");
        }
        skillRepository.delete(skill);
    }
}