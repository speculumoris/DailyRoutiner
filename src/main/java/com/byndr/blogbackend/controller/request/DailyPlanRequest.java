package com.byndr.blogbackend.controller.request;

import com.byndr.blogbackend.enums.CampType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DailyPlanRequest {

    private Integer dayNumber;
    private CampType campType;
    private String dailyTheme;
    private String achievements;
    private List<String> videoUrls;
    private List<TaskItemRequest> tasks;
}
