package com.hunters.guild.hunterGuild.domain.dto;

import lombok.Data;

@Data
public class Quest {

    private Long id;

    private String title;

    private String description;

    private int dangerLevel;

    private String hunterType;

    private int experienceReward;

    private int goldReward;

    private boolean paid;

    private QuestStatus status;

    private Long hunterId;

    private Hunter hunter;

    public Quest(Long id, String title,String description, int dangerLevel, String hunterType, int experienceReward,
                 int goldReward, QuestStatus status){
        this.id = id;
        this.title = title;
        this.description = description;
        this.dangerLevel = dangerLevel;
        this.hunterType = hunterType;
        this.experienceReward = experienceReward;
        this.goldReward = goldReward;
        this.status = status;
    }

    @Override
    public String toString() {
        return "Quest{" +
                "id=" + id +
                ", name='" + title + '\'' +
                ", description='" + description + '\'' +
                ", dangerLevel=" + dangerLevel +
                ", experienceReward=" + experienceReward +
                ", goldReward=" + goldReward +
                '}';
    }
}
