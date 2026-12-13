package com.hunters.guild.hunterGuild.repository;

import com.hunters.guild.hunterGuild.entity.HunterEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface HunterRepository extends JpaRepository<HunterEntity, Long> {

    List<HunterEntity> findByHunterClassAndRankGreaterThan(String hunterClass, int minLevel);
}
