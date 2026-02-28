package com.byndr.blogbackend.scheduler;

import com.byndr.blogbackend.entity.DailyPlan;
import com.byndr.blogbackend.entity.DailyProgress;
import com.byndr.blogbackend.entity.User;
import com.byndr.blogbackend.enums.CampType;
import com.byndr.blogbackend.repository.UserRepository;
import com.byndr.blogbackend.service.DailyProgressService;
import com.byndr.blogbackend.service.MailService;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
@RequiredArgsConstructor
public class NotificationScheduler {

    private final DailyProgressService dailyProgressService;
    private final MailService mailService;
    private final UserRepository userRepository;

    @Scheduled(cron = "0 0 7 * * *")
    public void sendDailyNotification() {
        List<User> activeUsers = userRepository.findAllByActiveTrue();

        for (User user : activeUsers) {
            if (user.getStartDate() == null)
                continue;

            long totalDaysSinceStart = ChronoUnit.DAYS.between(user.getStartDate(), LocalDate.now()) + 1;

            if (totalDaysSinceStart <= 0 || totalDaysSinceStart > 63)
                continue;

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
            } else {
                currentCamp = CampType.IRADE_KAMPI_V2;
                campDay = (int) (totalDaysSinceStart - 35);
            }

            DailyProgress progress = dailyProgressService.getDailyProgress(campDay, currentCamp);
            if (progress != null) {
                sendMailToUser(user, progress);
            }
        }
    }

    private void sendMailToUser(User user, DailyProgress progress) {
        Map<String, Object> variables = new HashMap<>();
        variables.put("userName", user.getName() != null ? user.getName() : "Savaşçı");
        variables.put("dayNumber", progress.getDayNumber());
        variables.put("dailyTheme", progress.getDailyTheme());
        variables.put("achievements", progress.getAchievements());
        variables.put("videoUrls", progress.getVideoUrls());
        variables.put("tasks", progress.getTasks());
        variables.put("token", user.getToken());
        variables.put("baseUrl", "http://localhost:8080"); // TODO: Use external property in production

        try {
            mailService.sendTemplateEmail(
                    user.getEmail(),
                    "GÜN " + progress.getDayNumber() + ": " + progress.getDailyTheme(),
                    "daily-notification",
                    variables);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
