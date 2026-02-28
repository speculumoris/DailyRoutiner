package com.byndr.blogbackend.controller;

import com.byndr.blogbackend.entity.DailyProgress;
import com.byndr.blogbackend.entity.User;
import com.byndr.blogbackend.enums.CampType;
import com.byndr.blogbackend.repository.UserRepository;
import com.byndr.blogbackend.service.DailyProgressService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.http.ResponseEntity;
import com.byndr.blogbackend.service.UserProgressService;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Controller
@RequiredArgsConstructor
public class WebController {

    private final UserRepository userRepository;
    private final DailyProgressService dailyProgressService;
    private final UserProgressService userProgressService;

    @GetMapping("/daily/tasks/{token}")
    public String showDailyTasks(@PathVariable String token, Model model) {
        User user = userRepository.findByToken(token)
                .orElseThrow(() -> new RuntimeException("Geçersiz link!"));

        if (user.getStartDate() == null) {
            model.addAttribute("error", "Kamp başlangıç tarihiniz ayarlanmamış.");
            return "error";
        }

        long totalDaysSinceStart = ChronoUnit.DAYS.between(user.getStartDate(), LocalDate.now()) + 1;

        if (totalDaysSinceStart <= 0) {
            model.addAttribute("message", "Kampınız henüz başlamadı. Başlangıç tarihi: " + user.getStartDate());
            return "info";
        }

        CampType currentCamp;
        int campDay;

        if (totalDaysSinceStart <= 7) {
            currentCamp = CampType.OZ_FARKINDALIK;
            campDay = (int) totalDaysSinceStart;
        } else if (totalDaysSinceStart <= 21) {
            currentCamp = CampType.ILK_ADIM;
            campDay = (int) (totalDaysSinceStart - 7);
        } else if (totalDaysSinceStart <= 35) {
            currentCamp = CampType.ZAMAN_YONETIMI;
            campDay = (int) (totalDaysSinceStart - 21);
        } else if (totalDaysSinceStart <= 63) {
            currentCamp = CampType.IRADE_KAMPI_V2;
            campDay = (int) (totalDaysSinceStart - 35);
        } else {
            model.addAttribute("message", "Tebrikler! 63 günlük maratonu tamamladınız.");
            return "info";
        }

        DailyProgress progress = dailyProgressService.getDailyProgress(campDay, currentCamp);

        if (progress == null) {
            model.addAttribute("error", "Bugüne ait görevler henüz sisteme yüklenmemiş.");
            return "error";
        }

        model.addAttribute("user", user);
        model.addAttribute("progress", progress);
        model.addAttribute("campDay", campDay);
        model.addAttribute("campName", currentCamp.getDisplayName());

        return "daily-tasks";
    }

    @PostMapping("/daily/tasks/{token}/save")
    @ResponseBody
    public ResponseEntity<String> saveTasks(@PathVariable String token, @RequestBody List<Long> completedTaskIds) {
        userProgressService.saveUserProgress(token, completedTaskIds);
        return ResponseEntity.ok("Success");
    }
}
