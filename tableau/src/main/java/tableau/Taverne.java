package tableau;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.HandlerMapping;
import org.springframework.web.reactive.handler.SimpleUrlHandlerMapping;
import org.springframework.web.reactive.socket.WebSocketHandler;
import org.springframework.web.reactive.socket.WebSocketMessage;
import reactor.core.publisher.Mono;
import reactor.core.publisher.Sinks;

import java.util.Map;

/** Bloc 10 : tout ce qu'un client envoie est renvoyé à tous les clients connectés. */
@Configuration
public class Taverne {

    /** La salle : un tuyau commun. tryEmitNext(texte) y dépose, asFlux() permet d'écouter. */
    private final Sinks.Many<String> salle = Sinks.many().multicast().directBestEffort();

    @Bean
    public HandlerMapping routesDeLaTaverne() {
        // Appelé une fois pour chaque client qui se connecte. "session" est SA connexion.
        WebSocketHandler chat = session -> {

            // A VOUS, étape 1 : écouter ce client.
            //   session.receive() est un Flux de messages.
            //   Pour chacun : en tirer le texte (map, WebSocketMessage::getPayloadAsText),
            //   puis l'afficher dans la console (doOnNext). Terminer par then().
            //   Testez : un onglet, un message, il apparaît dans la console du serveur.
            //
            // A VOUS, étape 2 : au lieu de l'afficher, le déposer dans la salle.
            Mono<Void> recevoir = Mono.never();

            // A VOUS, étape 3 : envoyer à ce client ce qui passe dans la salle.
            //   salle.asFlux() donne des textes ; session::textMessage en fait des messages ;
            //   session.send(...) les expédie.
            //   Testez : deux onglets, ils se parlent.
            Mono<Void> envoyer = Mono.never();

            // Fourni : les deux sens en même temps, tant que la connexion est ouverte
            return Mono.zip(recevoir, envoyer).then();
        };
        return new SimpleUrlHandlerMapping(Map.of("/taverne", chat), -1);
    }

    // BONUS : lancez un second serveur (--server.port=8083). Les deux salles ne s'entendent pas.
    // Faites passer les messages par RabbitMQ :
    //   1. dans une classe interne @Configuration (à part, sinon : cycle au démarrage), déclarez
    //      un FanoutExchange "taverne", une AnonymousQueue et le Binding entre les deux ;
    //   2. à la réception d'un client, envoyez le texte à l'exchange (RabbitTemplate) au lieu de la salle ;
    //   3. ajoutez un @RabbitListener sur votre queue, qui dépose le texte dans la salle.
}
