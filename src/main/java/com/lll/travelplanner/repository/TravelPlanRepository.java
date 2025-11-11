package com.lll.travelplanner.repository;

import com.lll.travelplanner.entity.PhoneVerification;
import com.lll.travelplanner.entity.TravelPlan;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TravelPlanRepository extends JpaRepository<TravelPlan, Long> {
}