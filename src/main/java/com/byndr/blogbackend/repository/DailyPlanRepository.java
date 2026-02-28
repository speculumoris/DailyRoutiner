package com.byndr.blogbackend.repository;

import com.byndr.blogbackend.entity.DailyPlan;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DailyPlanRepository extends JpaRepository<DailyPlan, Long> {
}
