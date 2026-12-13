package com.hunters.guild.hunterGuild.mapper;

import com.hunters.guild.hunterGuild.domain.dto.*;
import com.hunters.guild.hunterGuild.entity.HunterEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class HunterMapper {

    @Autowired
    private QuestMapper questMapper;

    public HunterEntity toEntity(Hunter hunter) {
        if (hunter == null) return null;

        // commons attributes
        HunterEntity entity = new HunterEntity();
        entity.setId(hunter.getId());
        entity.setName(hunter.getName());
        entity.setRank(hunter.getRank());
        entity.setExperience(hunter.getExperience());
        entity.setStatus(hunter.getStatus().toString());


        // Gestion du polymorphisme manuel
        if (hunter instanceof Mage) {
            entity.setHunterClass("Mage");
            entity.setMana(((Mage) hunter).getMana());
        } else if (hunter instanceof Warrior) {
            entity.setHunterClass("Warrior");
            entity.setStrength(((Warrior) hunter).getStrength());
        }

        return entity;
    }

    public Hunter toDomain(HunterEntity entity) {
        if (entity == null) return null;

        Hunter hunter;

        // La fabrique manuelle (Factory Pattern caché)
        if ("Mage".equals(entity.getHunterClass())) {
            hunter = new Mage(entity.getName(), entity.getRank(), entity.getExperience(), entity.getMana());
        } else if ("Warrior".equals(entity.getHunterClass())) {
            hunter = new Warrior(entity.getName(), entity.getRank(), entity.getExperience(), entity.getStrength());
        } else {
            throw new RuntimeException("Type de chasseur inconnu en base !");
        }

        hunter.setId(entity.getId());
        hunter.setStatus(HunterStatus.valueOf(entity.getStatus()));
        if (entity.getQuests() != null) {
            hunter.getQuests().addAll(entity.getQuests().stream()
                    .filter(questEntity -> questEntity.getStatus().equals(QuestStatus.PENDING))
                    .map(questMapper::toDomain)
                    .toList());
        }

        return hunter;
    }
}
