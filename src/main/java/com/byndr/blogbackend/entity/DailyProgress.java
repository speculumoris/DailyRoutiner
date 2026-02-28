package com.byndr.blogbackend.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.byndr.blogbackend.enums.CampType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "daily_progress")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DailyProgress {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int dayNumber;

    @Enumerated(EnumType.STRING)
    private CampType campType;

    private String dailyTheme;

    @Column(columnDefinition = "TEXT")
    private String achievements;

    @ElementCollection
    @CollectionTable(name = "daily_progress_videos", joinColumns = @JoinColumn(name = "daily_progress_id"))
    @Column(name = "video_url")
    @Builder.Default
    private List<String> videoUrls = new ArrayList<>();

    private LocalDate date;

    @OneToMany(mappedBy = "dailyProgress", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    @Builder.Default
    private List<DailyPlan> tasks = new ArrayList<>();
}
