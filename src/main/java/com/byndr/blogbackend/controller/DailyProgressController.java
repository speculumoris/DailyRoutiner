package com.byndr.blogbackend.controller;

import com.byndr.blogbackend.controller.request.DailyPlanRequest;
import com.byndr.blogbackend.enums.CampType;
import com.byndr.blogbackend.scheduler.NotificationScheduler;
import com.byndr.blogbackend.entity.DailyProgress;
import com.byndr.blogbackend.service.DailyPlanService;
import com.byndr.blogbackend.service.DailyProgressService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/daily-plans")
public class DailyProgressController {

    private final DailyProgressService dailyProgressService;
    private final DailyPlanService dailyPlanService;
    private final NotificationScheduler notificationScheduler;

    @PostMapping("/add")
    public ResponseEntity<String> createDailyProgress(@RequestBody DailyPlanRequest dailyPlanRequest) {
        dailyProgressService.createDailyProgress(dailyPlanRequest);
        return ResponseEntity.ok("Daily plan added successfully");

    }

    @GetMapping
    public ResponseEntity<DailyProgress> getDailyProgress(
            @RequestParam(name = "dayNumber") Integer dayNumber,
            @RequestParam(name = "campType") CampType campType) {
        return ResponseEntity.ok(dailyProgressService.getDailyProgress(dayNumber, campType));
    }

    @PostMapping("/add-bulk")
    public ResponseEntity<String> bulkAddDailyPlans(@RequestBody List<DailyPlanRequest> dailyPlanRequest) {

        dailyProgressService.bulkAddDaily(dailyPlanRequest);
        return ResponseEntity.ok("Daily plans added successfully");

    }

    @PatchMapping("/{taskId}/toggle")
    public ResponseEntity<String> updateComplete(@PathVariable Long taskId) {

        dailyPlanService.toggleTaskCompletion(taskId);

        return ResponseEntity.ok("Task status toggled successfully");

    }

    // UserController.java içine eklenecek
    @GetMapping("/test-mail")
    public ResponseEntity<String> triggerMail() {
        notificationScheduler.sendDailyNotification(); // Scheduler'ı manuel çalıştır
        return ResponseEntity.ok("Mail gönderim işlemi tetiklendi. Mail kutunu kontrol et!");
    }

}
