package com.hunters.guild.hunterGuild.controller;

import com.hunters.guild.hunterGuild.domain.dto.AssignmentRequest;
import com.hunters.guild.hunterGuild.domain.dto.Quest;
import com.hunters.guild.hunterGuild.domain.dto.QuestRequest;
import com.hunters.guild.hunterGuild.domain.dto.QuestStatus;
import com.hunters.guild.hunterGuild.domain.dto.RewardRequest;
import com.hunters.guild.hunterGuild.service.QuestService;
import jakarta.validation.Valid;
import org.springframework.hateoas.EntityModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@RestController
@RequestMapping("/api/quests")
public class QuestController {

    // Bloc 7 : le contrat v2 de la liste. La v1 reste la quête métier, inchangée.
    public record QuestV2(Long id, String title, String description, int dangerLevel, int experienceReward,
                          int goldReward, QuestStatus status, List<String> hunterTypes) {}

    private final QuestService questService;

    public QuestController(QuestService questService) {
        this.questService = questService;
    }

    // Bloc 4, besoin 1 : un filtre est un paramètre, pas une nouvelle ressource
    @GetMapping(version = "1")
    public List<Quest> listV1(@RequestParam(required = false) String hunterType,
                              @RequestParam(required = false) QuestStatus status) {
        return questService.search(hunterType, status);
    }

    @GetMapping(version = "2")
    public List<QuestV2> listV2(@RequestParam(required = false) String hunterType,
                                @RequestParam(required = false) QuestStatus status) {
        return questService.search(hunterType, status).stream()
                .map(q -> new QuestV2(q.getId(), q.getTitle(), q.getDescription(), q.getDangerLevel(),
                        q.getExperienceReward(), q.getGoldReward(), q.getStatus(), classes(q.getHunterType())))
                .toList();
    }

    private static List<String> classes(String type) {
        return "Mixte".equals(type) ? List.of("Mage", "Warrior") : List.of(type);
    }

    // Besoin 3
    @PostMapping
    public ResponseEntity<Quest> publish(@Valid @RequestBody QuestRequest request) {
        Quest quest = questService.publish(request.toQuest());
        URI location = linkTo(methodOn(QuestController.class).getQuest(quest.getId())).toUri();
        return ResponseEntity.created(location).body(quest);
    }

    // Besoin 4
    @PatchMapping("/{id}")
    public Quest updateReward(@PathVariable Long id, @Valid @RequestBody RewardRequest request) {
        return questService.updateGoldReward(id, request.goldReward());
    }

    // Bloc 6 : la quête indique elle-même ce qu'on peut en faire
    @GetMapping("/{id}")
    public EntityModel<Quest> getQuest(@PathVariable Long id) {
        Quest quest = questService.getQuest(id);
        EntityModel<Quest> model = EntityModel.of(quest,
                linkTo(methodOn(QuestController.class).getQuest(id)).withSelfRel());
        if (quest.getStatus() == QuestStatus.TODO) {
            model.add(linkTo(methodOn(QuestController.class).assign(id, null)).withRel("assign"));
        }
        if (quest.getStatus() == QuestStatus.PENDING) {
            model.add(linkTo(methodOn(QuestController.class).completeQuest(id)).withRel("complete"));
        }
        return model;
    }

    // Besoin 5
    @PostMapping("/{id}/assignments")
    public ResponseEntity<Quest> assign(@PathVariable Long id, @Valid @RequestBody AssignmentRequest request) {
        Quest quest = questService.assignQuest(request.hunterId(), id);
        URI location = linkTo(methodOn(QuestController.class).getQuest(id)).toUri();
        return ResponseEntity.created(location).body(quest);
    }

    @PatchMapping("/{id}/complete")
    public ResponseEntity<Void> completeQuest(@PathVariable Long id) {
        questService.completeQuest(id);
        return ResponseEntity.noContent().build();
    }
}
