package com.r6siege.proleaguepredictor.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "players")
@Data
public class Player {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String username;

    @Column(nullable = false)
    private String platform;

    @ManyToOne
    @JoinColumn(name = "team_id")
    private Team team;

    // Stats from R6Data API
    private Integer kills;
    private Integer deaths;
    private Double kdRatio;
    private Double winRate;
    private Integer level;

    @Column(name = "last_updated")
    private LocalDateTime lastUpdated;
}

