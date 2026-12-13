package com.hunters.guild.hunterGuild.domain.dto;

import jakarta.validation.constraints.NotNull;

public record AssignmentRequest(@NotNull Long hunterId) {}
