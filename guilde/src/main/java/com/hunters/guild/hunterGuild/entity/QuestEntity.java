package com.hunters.guild.hunterGuild.entity;

import com.hunters.guild.hunterGuild.domain.dto.QuestStatus;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class QuestEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "hunter_id")
    private HunterEntity hunter;

    private String title;

    private String description;

    private int dangerLevel;

    private int xpReward;

    private int goldReward;

    private String hunterType;

    @Enumerated(EnumType.STRING)
    private QuestStatus status;

    private boolean paid;
}
