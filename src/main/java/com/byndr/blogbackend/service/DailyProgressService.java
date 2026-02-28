package com.byndr.blogbackend.service;

import com.byndr.blogbackend.controller.request.DailyPlanRequest;
import com.byndr.blogbackend.entity.DailyPlan;
import com.byndr.blogbackend.entity.DailyProgress;
import com.byndr.blogbackend.repository.DailyProgressRepository;
import com.byndr.blogbackend.enums.CampType;
import com.byndr.blogbackend.enums.TaskIdentity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DailyProgressService {

    private final DailyProgressRepository dailyPlanRepository;

    public DailyProgress createDailyProgress(DailyPlanRequest request) {

        return dailyPlanRepository.findByDayNumberAndCampType(request.getDayNumber(), request.getCampType())
                .orElseGet(() -> {
                    DailyProgress dailyProgress = DailyProgress.builder()
                            .dayNumber(request.getDayNumber())
                            .campType(request.getCampType())
                            .dailyTheme(request.getDailyTheme())
                            .achievements(request.getAchievements())
                            .videoUrls(request.getVideoUrls() != null ? request.getVideoUrls() : new ArrayList<>())
                            .date(LocalDate.now())
                            .build();

                    List<DailyPlan> dailyPlanList = request.getTasks().stream().map(task -> {
                        return DailyPlan.builder()
                                .identity(task.getIdentity())
                                .dynamicTarget(task.getDynamicTarget())
                                .contentUrl(task.getContentUrl())
                                .completed(false)
                                .description(task.getDescription())
                                .dailyProgress(dailyProgress)
                                .build();
                    }).collect(Collectors.toList());

                    dailyProgress.setTasks(dailyPlanList);

                    return dailyPlanRepository.save(dailyProgress);

                });

    }

    public DailyProgress getDailyProgress(Integer dayNumber, CampType campType) {

        return dailyPlanRepository.findByDayNumberAndCampType(dayNumber, campType).orElse(null);
    }

    @Transactional
    public void bulkAddDaily(List<DailyPlanRequest> dailyPlanRequests) {
        for (DailyPlanRequest request : dailyPlanRequests) {
            DailyProgress dailyProgress = dailyPlanRepository
                    .findByDayNumberAndCampType(request.getDayNumber(), request.getCampType()).orElseGet(() -> {
                        DailyProgress newProgress = DailyProgress.builder()
                                .dayNumber(request.getDayNumber())
                                .campType(request.getCampType())
                                .dailyTheme(request.getDailyTheme())
                                .achievements(request.getAchievements())
                                .videoUrls(request.getVideoUrls() != null ? request.getVideoUrls() : new ArrayList<>())
                                .date(LocalDate.now())
                                .tasks(new ArrayList<>())
                                .build();
                        return newProgress;
                    });

            // Update fields if they are missing or need enrichment
            dailyProgress.setDailyTheme(request.getDailyTheme());
            dailyProgress.setAchievements(request.getAchievements());
            if (request.getVideoUrls() != null && !request.getVideoUrls().isEmpty()) {
                dailyProgress.setVideoUrls(request.getVideoUrls());
            }

            // Mevcut görevlerin identity'lerini al
            Set<TaskIdentity> existingIdentities = dailyProgress.getTasks().stream()
                    .map(DailyPlan::getIdentity)
                    .collect(Collectors.toSet());

            // Sadece veritabanında olmayan görevleri filtrele ve listeye ekle
            List<DailyPlan> newTasks = request.getTasks().stream()
                    .filter(taskReq -> !existingIdentities.contains(taskReq.getIdentity()))
                    .map(task -> DailyPlan.builder()
                            .identity(task.getIdentity())
                            .dynamicTarget(task.getDynamicTarget())
                            .contentUrl(task.getContentUrl())
                            .completed(false)
                            .description(task.getDescription())
                            .dailyProgress(dailyProgress)
                            .build())
                    .collect(Collectors.toList());

            if (!newTasks.isEmpty()) {
                dailyProgress.getTasks().addAll(newTasks);
                dailyPlanRepository.save(dailyProgress);
            }
        }
    }
}
