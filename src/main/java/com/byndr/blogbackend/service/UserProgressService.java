package com.byndr.blogbackend.service;

import com.byndr.blogbackend.entity.DailyPlan;
import com.byndr.blogbackend.entity.User;
import com.byndr.blogbackend.entity.UserTaskProgress;
import com.byndr.blogbackend.repository.DailyPlanRepository;
import com.byndr.blogbackend.repository.UserProgressRepository;
import com.byndr.blogbackend.repository.UserRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserProgressService {

    private final UserProgressRepository userProgressRepository;
    private final DailyPlanRepository dailyPlanRepository;
    private final UserRepository userRepository;

    @Transactional
    public void saveUserProgress(String token, List<Long> taskIds) {

        User user = userRepository.findByToken(token)
                .orElseThrow(() -> new RuntimeException("Kullanıcı bulunamadı!"));

        userProgressRepository.deleteByUserAndCompletionDate(user, LocalDate.now());

        if (taskIds != null && !taskIds.isEmpty()) {
            List<DailyPlan> tasksToAdd = dailyPlanRepository.findAllById(taskIds);

            for (DailyPlan dailyPlan : tasksToAdd) {

                UserTaskProgress userTaskProgress = UserTaskProgress.builder()
                        .user(user)
                        .task(dailyPlan)
                        .completed(true)
                        .completionDate(LocalDate.now())
                        .build();

                userProgressRepository.save(userTaskProgress);
            }
        }

    }
}
