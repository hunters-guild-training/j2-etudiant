package com.hunters.guild.hunterGuild.controller;

import com.hunters.guild.hunterGuild.domain.dto.Hunter;
import com.hunters.guild.hunterGuild.domain.dto.Mage;
import com.hunters.guild.hunterGuild.domain.dto.Quest;
import com.hunters.guild.hunterGuild.domain.dto.Warrior;
import com.hunters.guild.hunterGuild.service.GuildService;
import com.hunters.guild.hunterGuild.service.QuestService;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/hunters")
@Tag(name = "Hunters", description = "Gestion des Hunters au sein de la guilde")
public class HunterController {

    private final GuildService guildService;
    private final QuestService questService;

    public HunterController(GuildService guildService, QuestService questService) {
        this.guildService = guildService;
        this.questService = questService;
    }

    @GetMapping
    @ApiResponse(responseCode = "200",
            content = @Content(array = @ArraySchema(schema = @Schema(oneOf = {Mage.class, Warrior.class}))))
    public List<Hunter> listHunters() {
        return guildService.getHunters();
    }

    @GetMapping("/{id}")
    @ApiResponse(responseCode = "200", content = @Content(schema = @Schema(oneOf = {Mage.class, Warrior.class})))
    public Hunter getHunter(@PathVariable Long id) {
        return guildService.getHunterDetails(id);
    }

    // Bloc 4, besoin 2 : les quêtes d'un chasseur sont une sous-ressource du chasseur
    @GetMapping("/{id}/quests")
    public List<Quest> getQuestsOfHunter(@PathVariable Long id) {
        return questService.getQuestsOfHunter(id);
    }

    @GetMapping("/masterMage")
    public List<Hunter> getMasterMages(@RequestParam Integer minLevel) {
        return guildService.getMasterMage("Mage", minLevel);
    }

    @PostMapping
    public void recruitHunter(@Valid @RequestBody Hunter hunter) {
        guildService.recruit(hunter);
    }

    @PatchMapping("/{id}")
    public Hunter updateHunter(@PathVariable Long id, @RequestBody Hunter hunter) {
        return guildService.update(id, hunter);
    }

    @DeleteMapping("/dismiss")
    public void dismissHunter(@RequestParam Long id) {
        guildService.dismiss(id);
    }
}
