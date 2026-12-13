package com.hunters.guild.hunterGuild.controller;

import com.hunters.guild.hunterGuild.service.Heraut;
import org.springframework.web.bind.annotation.*;

/** Fourni : le banc d'essai du jour 2. Rien à écrire ici. */
@RestController
@RequestMapping("/api/essais")
public class EssaisController {

    private final Heraut heraut;

    public EssaisController(Heraut heraut) {
        this.heraut = heraut;
    }

    /** Bloc 3 : un ordre que le Trésor ne peut pas accepter. */
    @PostMapping("/maudit")
    public void maudit() {
        ordre("maudit", "{\"queteId\":999,\"montant\":-50}");
    }

    /** Bloc 3 : le même ordre, une seconde fois. */
    @PostMapping("/rejouer/{queteId}")
    public void rejouer(@PathVariable long queteId, @RequestParam(defaultValue = "50") int montant) {
        ordre("quete-" + queteId, "{\"queteId\":" + queteId + ",\"montant\":" + montant + "}");
    }

    /** Bloc 5 : la guilde ajoute un champ à ses ordres. */
    @PostMapping("/champ-ajoute")
    public void champAjoute() {
        ordre("quete-900", "{\"queteId\":900,\"montant\":50,\"devise\":\"couronne\"}");
    }

    /** Bloc 5 : la guilde renomme un champ de ses ordres. */
    @PostMapping("/champ-renomme")
    public void champRenomme() {
        ordre("quete-901", "{\"queteId\":901,\"somme\":50}");
    }

    /** Bloc 5 : dix évènements numérotés, d'un coup. */
    @PostMapping("/rafale")
    public void rafale() {
        for (int i = 1; i <= 10; i++) {
            heraut.envoyerBrut("quete.terminee", "", "rafale-" + i,
                    "{\"queteId\":" + i + ",\"titre\":\"Evenement " + i + "\"}");
        }
    }

    private void ordre(String identifiant, String json) {
        heraut.envoyerBrut("", "solde", identifiant, json);
    }
}
