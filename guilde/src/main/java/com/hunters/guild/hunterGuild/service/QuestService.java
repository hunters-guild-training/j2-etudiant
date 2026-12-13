package com.hunters.guild.hunterGuild.service;

import com.hunters.guild.hunterGuild.domain.dto.HunterStatus;
import com.hunters.guild.hunterGuild.domain.dto.Quest;
import com.hunters.guild.hunterGuild.domain.dto.QuestStatus;
import com.hunters.guild.hunterGuild.entity.HunterEntity;
import com.hunters.guild.hunterGuild.entity.QuestEntity;
import com.hunters.guild.hunterGuild.exception.custom.HunterNotFound;
import com.hunters.guild.hunterGuild.exception.custom.HunterUnavailable;
import com.hunters.guild.hunterGuild.mapper.QuestMapper;
import com.hunters.guild.hunterGuild.repository.HunterRepository;
import com.hunters.guild.hunterGuild.repository.QuestRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuestService {

    private final QuestRepository questRepository;
    private final HunterRepository hunterRepository;
    private final QuestMapper questMapper;
    private final TresorClient tresorClient;
    private final Heraut heraut;

    public QuestService(QuestRepository questRepository, HunterRepository hunterRepository,
                        QuestMapper questMapper, TresorClient tresorClient,
                        Heraut heraut) {
        this.questRepository = questRepository;
        this.hunterRepository = hunterRepository;
        this.questMapper = questMapper;
        this.tresorClient = tresorClient;
        this.heraut = heraut;
    }

    public Quest publish(Quest quest) {
        if (quest.getExperienceReward() > 500) {
            quest.setExperienceReward(500);
        }
        return questMapper.toDomain(questRepository.save(questMapper.toEntity(quest)));
    }

    /** Les quêtes, filtrées. Un filtre nul est ignoré. Une quête « Mixte » convient à toutes les classes. */
    public List<Quest> search(String hunterType, QuestStatus status) {
        return questRepository.findAll().stream()
                .filter(q -> hunterType == null || hunterType.equals(q.getHunterType()) || "Mixte".equals(q.getHunterType()))
                .filter(q -> status == null || status == q.getStatus())
                .map(questMapper::toDomain)
                .toList();
    }

    public List<Quest> getQuestsOfHunter(Long hunterId) {
        if (!hunterRepository.existsById(hunterId)) {
            throw new HunterNotFound("Hunter with id " + hunterId + " not found");
        }
        return questRepository.findByHunterId(hunterId).stream()
                .map(questMapper::toDomain)
                .toList();
    }

    public Quest updateGoldReward(Long questId, int goldReward) {
        QuestEntity quest = questRepository.findById(questId)
                .orElseThrow(() -> new EntityNotFoundException("Quest not found"));
        quest.setGoldReward(goldReward);
        return questMapper.toDomain(questRepository.save(quest));
    }

    public Quest getQuest(Long id) {
        return questMapper.toDomain(questRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Quest not found")));
    }

    @Transactional
    public Quest assignQuest(Long hunterId, Long questId) {
        HunterEntity hunter = hunterRepository.findById(hunterId)
                .orElseThrow(() -> new EntityNotFoundException("Hunter not found"));

        QuestEntity quest = questRepository.findById(questId)
                .orElseThrow(() -> new EntityNotFoundException("Quest not found"));

        if (quest.getStatus() != QuestStatus.TODO) {
            throw new IllegalStateException("Quest is not open");
        }

        if (!HunterStatus.AVAILABLE.name().equals(hunter.getStatus())) {
            throw new HunterUnavailable("Hunter is not available");
        }

        if (isHunterTooWeak(hunter, quest)) {
            throw new IllegalArgumentException("Chasseur trop faible !");
        }

        hunter.setStatus(HunterStatus.BUSY.name());
        hunterRepository.save(hunter);

        quest.setHunter(hunter);
        quest.setStatus(QuestStatus.PENDING);

        return questMapper.toDomain(questRepository.save(quest));
    }

    public boolean isHunterTooWeak(HunterEntity hunter, QuestEntity quest) {
        return hunter.getRank() + 2 < quest.getDangerLevel();
    }

    public void completeQuest(Long questId) {
        QuestEntity quest = questRepository.findById(questId)
                .orElseThrow(() -> new EntityNotFoundException("Quest not found"));
        if (quest.getStatus() != QuestStatus.PENDING) {
            throw new IllegalStateException("Quest is not in progress");
        }
        quest.setStatus(QuestStatus.DONE);

        HunterEntity hunter = hunterRepository.findById(quest.getHunter().getId())
                .orElseThrow(() -> new HunterNotFound("Hunter with id " + quest.getHunter().getId() + " not found"));

        questRepository.save(quest);

        hunter.setStatus(HunterStatus.AVAILABLE.name());
        hunter.setExperience(hunter.getExperience() + quest.getXpReward());
        updateHunterRank(hunter);
        hunterRepository.save(hunter);

        // A VOUS (bloc 2) : ne plus téléphoner au Trésor, lui laisser un ordre (voir Heraut).
        // A VOUS (bloc 4) : annoncer aussi que la quête est terminée.
        tresorClient.payer(quest.getId(), quest.getGoldReward());
    }

    /** Appelé quand le Trésor confirme le paiement. Sans effet s'il l'a déjà fait. */
    public void markPaid(Long questId) {
        QuestEntity quest = questRepository.findById(questId)
                .orElseThrow(() -> new EntityNotFoundException("Quest not found"));
        if (!quest.isPaid()) {
            quest.setPaid(true);
            questRepository.save(quest);
        }
    }

    private void updateHunterRank(HunterEntity hunter) {
        if (hunter.getExperience() >= 100) {
            hunter.setRank(hunter.getRank() + 1);
            hunter.setExperience(0);
        }
    }
}
