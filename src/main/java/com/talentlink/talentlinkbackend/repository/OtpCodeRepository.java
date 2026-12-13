package com.talentlink.talentlinkbackend.repository;

import com.talentlink.talentlinkbackend.entity.OtpCode;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.Optional;

@Repository
public interface OtpCodeRepository extends JpaRepository<OtpCode, Long> {

    Optional<OtpCode> findByEmailAndCodeAndIsUsedFalse(String email, String code);

    @Modifying
    @Query("UPDATE OtpCode o SET o.isExpired = true WHERE o.expiresAt < :now AND o.isUsed = false")
    void markExpiredOtps(@Param("now") LocalDateTime now);

    @Query("SELECT o FROM OtpCode o WHERE o.email = :email ORDER BY o.createdAt DESC")
    Optional<OtpCode> findLatestByEmail(@Param("email") String email);
}