package tableau;

import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;

import java.time.Duration;

/**
 * Fourni (bloc 8) : 200 chasseurs ouvrent la traque en même temps, pendant 5 secondes.
 * Argument : "flux" (défaut) ou "naive". TableauApp doit tourner.
 */
public class Foule {
    public static void main(String[] args) {
        String chemin = args.length > 0 ? args[0] : "flux";
        WebClient serveur = WebClient.create("http://localhost:" + System.getProperty("port", "8082"));

        Long servis = Flux.range(1, 200)
                .flatMap(chasseur -> serveur.get().uri("/traque/{chemin}", chemin)
                        .retrieve()
                        .bodyToFlux(Traque.Position.class)
                        .take(Duration.ofSeconds(5))
                        .count()
                        .onErrorReturn(0L), 200)
                .filter(recues -> recues > 0)
                .count()
                .block(Duration.ofSeconds(30));

        System.out.println(chemin + " : " + servis + " chasseurs sur 200 voient le griffon");
    }
}
