package com.hunters.guild.hunterGuild.service;

import com.hunters.guild.hunterGuild.domain.dto.Hunter;
import com.hunters.guild.hunterGuild.entity.HunterEntity;
import com.hunters.guild.hunterGuild.exception.custom.HunterNotFound;
import com.hunters.guild.hunterGuild.mapper.HunterMapper;
import com.hunters.guild.hunterGuild.repository.HunterRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GuildService {

    private final HunterRepository hunterRepository;
    private final HunterMapper hunterMapper;

    public GuildService(HunterRepository hunterRepository, HunterMapper hunterMapper) {
        this.hunterRepository = hunterRepository;
        this.hunterMapper = hunterMapper;
    }

    public void recruit(Hunter hunter) {
        hunterRepository.save(hunterMapper.toEntity(hunter));
    }

    /** Remplace le chasseur d'identifiant id par celui reçu. */
    public Hunter update(Long id, Hunter hunter) {
        if (!hunterRepository.existsById(id)) {
            throw new HunterNotFound("Hunter with id " + id + " not found");
        }
        HunterEntity entity = hunterMapper.toEntity(hunter);
        entity.setId(id);
        return hunterMapper.toDomain(hunterRepository.save(entity));
    }

    public void dismiss(Long id) {
        HunterEntity entity = hunterRepository.findById(id)
                .orElseThrow(() -> new HunterNotFound("Hunter with id " + id + " not found"));
        hunterRepository.delete(entity);
    }

    public List<Hunter> getHunters() {
        return hunterRepository.findAll().stream()
                .map(hunterMapper::toDomain)
                .toList();
    }

    public Hunter getHunterDetails(Long id) {
        HunterEntity hunterEntity = hunterRepository.findById(id)
                .orElseThrow(() -> new HunterNotFound("Hunter with id " + id + " not found"));
        return hunterMapper.toDomain(hunterEntity);
    }

    public List<Hunter> getMasterMage(String hunterClass, int minLevel) {
        return hunterRepository.findByHunterClassAndRankGreaterThan(hunterClass, minLevel).stream()
                .map(hunterMapper::toDomain)
                .toList();
    }
}
