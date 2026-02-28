package com.byndr.blogbackend.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String email;

    private String name;

    @Column(name = "start_date")
    private LocalDate startDate;

    @Column(unique = true, nullable = false)
    @Builder.Default
    private String token = java.util.UUID.randomUUID().toString();

    @Builder.Default
    private boolean active = true;
}
