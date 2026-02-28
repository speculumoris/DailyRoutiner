package com.byndr.blogbackend.service;


import com.byndr.blogbackend.entity.DailyPlan;
import com.byndr.blogbackend.repository.DailyPlanRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class DailyPlanService {

    private final DailyPlanRepository dailyPlanRepository;

    @Transactional
    public void toggleTaskCompletion(Long taskId){
        DailyPlan dailyPlan= dailyPlanRepository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Task not found! ID: " + taskId));

        dailyPlan.setCompleted(!dailyPlan.isCompleted());
        dailyPlanRepository.save(dailyPlan);
    }
}
