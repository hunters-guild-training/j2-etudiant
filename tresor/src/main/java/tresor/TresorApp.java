package tresor;

import org.springframework.amqp.core.Message;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.QueueBuilder;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.nio.charset.StandardCharsets;

@SpringBootApplication
public class TresorApp {

    // A VOUS (bloc 2) : votre copie du contrat, un record OrdrePaiement. Le Trésor ne partage aucun code avec la guilde.

    @Value("${tresor.duree-paiement-ms:0}")
    private long dureePaiement;

    public static void main(String[] args) {
        SpringApplication.run(TresorApp.class, args);
    }

    /** Fourni : les messages arrivent en JSON. */
    @Bean
    MessageConverter enJson() {
        return new JacksonJsonMessageConverter();
    }

    /** La queue des ordres. */
    @Bean
    Queue solde() {
        // A VOUS (bloc 3) : que devient un ordre rejete ?
        return QueueBuilder.durable("solde").build();
    }

    @RabbitListener(queues = "solde")
    public void payer(Message message) throws InterruptedException {
        String corps = new String(message.getBody(), StandardCharsets.UTF_8);
        String cle = message.getMessageProperties().getMessageId();
        System.out.println("RECU " + cle + " : " + corps);

        // A VOUS (bloc 2) : recevoir un OrdrePaiement plutôt que du texte brut (la clé : en-tête AmqpHeaders.MESSAGE_ID),
        // refuser (exception) un montant nul ou négatif, simuler le paiement (dureePaiement), annoncer "PAYE ...".
        // A VOUS (bloc 3) : et si le meme ordre arrive deux fois ?
    }
}
