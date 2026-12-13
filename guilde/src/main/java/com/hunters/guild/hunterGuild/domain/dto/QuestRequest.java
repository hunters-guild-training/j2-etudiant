package com.hunters.guild.hunterGuild.domain.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

/** Ce qu'un client a le droit de dire d'une quête : ni id, ni statut, ni paiement. */
public record QuestRequest(
        @NotBlank(message = "Une quête doit avoir un titre") String title,
        String description,
        @Min(1) int dangerLevel,
        @NotBlank String hunterType,
        @PositiveOrZero int experienceReward,
        @Positive int goldReward) {

    public Quest toQuest() {
        return new Quest(null, title, description, dangerLevel, hunterType,
                experienceReward, goldReward, QuestStatus.TODO);
    }
}
