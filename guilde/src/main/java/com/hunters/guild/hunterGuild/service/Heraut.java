package com.hunters.guild.hunterGuild.service;

import org.springframework.amqp.core.FanoutExchange;
import org.springframework.amqp.core.MessageBuilder;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;

/** Le héraut de la guilde : tout ce qu'elle dit à ses satellites passe par lui. */
@Component
public class Heraut {

    private final RabbitTemplate rabbit;

    public Heraut(RabbitTemplate rabbit) {
        this.rabbit = rabbit;
    }

    // A VOUS (bloc 2) : le contrat d'un ordre de paiement, un record OrdrePaiement (quête, montant).
    // A VOUS (bloc 4) : le contrat d'une annonce, un record QueteTerminee (quête, titre).

    @Bean
    FanoutExchange quetesTerminees() {
        return new FanoutExchange("quete.terminee");
    }

    /** Un ordre de paiement, dans la queue "solde". */
    public void ordonnerPaiement(long queteId, int montant) {
        // A VOUS (bloc 2) : envoyer un OrdrePaiement, avec la clé "quete-<numéro>" (le banc d'essai s'en sert).
    }

    /** « La quête est terminée » : à qui veut l'entendre. */
    public void annoncer(long queteId, String titre) {
        // A VOUS (bloc 4) : publier une QueteTerminee pour tous ceux qui veulent l'entendre.
    }

    /** Fourni. L'exchange "" vise directement la queue nommée par la clé. */
    public void envoyer(String exchange, String cle, String identifiant, Object contenu) {
        rabbit.convertAndSend(exchange, cle, contenu, message -> {
            message.getMessageProperties().setMessageId(identifiant);
            return message;
        });
    }

    /** Fourni, pour le banc d'essai : un JSON écrit à la main, éventuellement faux. */
    public void envoyerBrut(String exchange, String cle, String identifiant, String json) {
        var message = MessageBuilder.withBody(json.getBytes(StandardCharsets.UTF_8))
                .setContentType("application/json")
                .setMessageId(identifiant)
                .build();
        rabbit.send(exchange, cle, message);
    }
}
