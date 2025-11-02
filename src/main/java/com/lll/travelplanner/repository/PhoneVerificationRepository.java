package com.lll.travelplanner.repository;

import com.lll.travelplanner.entity.PhoneVerification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.OffsetDateTime;
import java.util.Optional;

/**
 * @author kunduin
 */
@Repository
public interface PhoneVerificationRepository extends JpaRepository<PhoneVerification, Long> {

    Optional<PhoneVerification> findByPhone(String phone);

    void deleteByCodeTimeBefore(OffsetDateTime offsetDateTime);

}
