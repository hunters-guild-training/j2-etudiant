package com.hunters.guild.hunterGuild.domain.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record RewardRequest(@NotNull @Positive Integer goldReward) {}
