package com.hunters.guild.hunterGuild.mapper;

import com.hunters.guild.hunterGuild.domain.dto.Quest;
import com.hunters.guild.hunterGuild.entity.QuestEntity;
import org.springframework.stereotype.Component;

@Component
public class QuestMapper {

    public QuestEntity toEntity(Quest quest) {
        if (quest == null) return null;

        // commons attributes
        QuestEntity entity = new QuestEntity();
        entity.setId(quest.getId());
        entity.setTitle(quest.getTitle());
        entity.setDescription(quest.getDescription());
        entity.setDangerLevel(quest.getDangerLevel());
        entity.setHunterType(quest.getHunterType());
        entity.setXpReward(quest.getExperienceReward());
        entity.setGoldReward(quest.getGoldReward());
        entity.setStatus(quest.getStatus());
        entity.setPaid(quest.isPaid());

        // quest ne contient qu'un hunterId, ce n'est pas au mapper d'aller chercher le hunter entier, responsabilité du service

        return entity;
    }

    public Quest toDomain(QuestEntity entity) {
        if (entity == null) return null;

        Quest quest = new Quest(entity.getId(), entity.getTitle(), entity.getDescription(), entity.getDangerLevel(),
                entity.getHunterType(), entity.getXpReward(), entity.getGoldReward(), entity.getStatus());

        quest.setPaid(entity.isPaid());
        if (entity.getHunter() != null) {
            quest.setHunterId(entity.getHunter().getId());
        }

        return quest;
    }
}
