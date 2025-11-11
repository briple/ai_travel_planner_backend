package com.lll.travelplanner.repository;

import com.lll.travelplanner.entity.PhoneVerification;
import com.lll.travelplanner.entity.TravelPlan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;


@Repository
public interface TravelPlanRepository extends JpaRepository<TravelPlan, Long> {
    List<TravelPlan> findByUserId(Long userId);

    Optional<TravelPlan> findByUserIdAndIsSavedTrue(Long userId);
}