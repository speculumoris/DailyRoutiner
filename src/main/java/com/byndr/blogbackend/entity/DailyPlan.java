package com.byndr.blogbackend.entity;

import com.byndr.blogbackend.enums.TaskIdentity;
import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "daily_plans")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DailyPlan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TaskIdentity identity;

    private String dynamicTarget;

    @Column(name = "is_completed")
    private boolean completed;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(name = "content_url", length = 512)
    private String contentUrl;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "daily_progress_id")
    @JsonBackReference
    private DailyProgress dailyProgress;
}