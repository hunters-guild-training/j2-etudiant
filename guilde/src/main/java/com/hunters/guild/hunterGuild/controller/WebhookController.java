package com.hunters.guild.hunterGuild.controller;

import com.hunters.guild.hunterGuild.service.QuestService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/** Bloc 10 : le Trésor nous rappelle ici quand un paiement est fait. */
@RestController
@RequestMapping("/api/webhooks")
public class WebhookController {

    public record AvisPaiement(long quete, int montant) {}

    private final QuestService questService;

    public WebhookController(QuestService questService) {
        this.questService = questService;
    }

    @PostMapping("/tresor")
    public void paiementRecu(@RequestBody AvisPaiement avis) {
        questService.markPaid(avis.quete());
    }
}
