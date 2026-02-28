package com.byndr.blogbackend.repository;

import com.byndr.blogbackend.entity.DailyProgress;
import com.byndr.blogbackend.enums.CampType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface DailyProgressRepository extends JpaRepository<DailyProgress, Long> {

    Optional<DailyProgress> findByDayNumberAndCampType(int dayNumber, CampType campType);
}
