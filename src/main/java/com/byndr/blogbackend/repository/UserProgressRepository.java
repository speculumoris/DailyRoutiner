package com.byndr.blogbackend.repository;

import com.byndr.blogbackend.entity.User;
import com.byndr.blogbackend.entity.DailyPlan;
import com.byndr.blogbackend.entity.UserTaskProgress;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface UserProgressRepository extends JpaRepository<UserTaskProgress, Long> {
    Optional<UserTaskProgress> findByUserAndTask(User user, DailyPlan task);

    void deleteByUserAndTaskIn(User user, List<DailyPlan> tasks);

    void deleteByUserAndCompletionDate(User user, LocalDate now);
}
