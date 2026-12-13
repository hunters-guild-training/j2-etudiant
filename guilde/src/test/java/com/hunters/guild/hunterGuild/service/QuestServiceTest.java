package com.hunters.guild.hunterGuild.service;

import com.hunters.guild.hunterGuild.entity.HunterEntity;
import com.hunters.guild.hunterGuild.entity.QuestEntity;
import com.hunters.guild.hunterGuild.repository.QuestRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertTrue;

@ExtendWith(MockitoExtension.class)
class QuestServiceTest {

    @InjectMocks
    private QuestService questService;

    @Mock
    private QuestRepository questRepository;

    @Test
    void assignQuest() {
        // GIVEN
        HunterEntity hunter = new HunterEntity();
        hunter.setRank(2);

        QuestEntity quest = new QuestEntity();
        quest.setDangerLevel(5);

        // WHEN
        boolean isHunterEnoughRanked = questService.isHunterTooWeak(hunter, quest);

        // THEN
        assertTrue(isHunterEnoughRanked);
    }
}