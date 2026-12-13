package tableau;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

import java.time.Duration;

/** La traque du griffon : son collier émet sa position dix fois par seconde. */
@RestController
public class Traque {

    public record Position(long numero, int x, int y) {}

    /** Fourni : le collier. Une position toutes les 100 ms, la même pour tous les chasseurs. */
    private final Flux<Position> griffon = Flux.interval(Duration.ofMillis(100))
            .map(Traque::position)
            .share();

    // A VOUS (bloc 8) : GET /traque/flux pousse les positions au navigateur (Server-Sent Events).
    // Ensuite : affichez un message quand un chasseur arrive (doOnSubscribe) et quand il part (doOnCancel).
    // Enfin : un chasseur trop lent ne doit recevoir que la dernière position.

    /** Fourni, l'erreur à ne pas faire (bloc 8) : attendre en bloquant le thread qui sert tout le monde. */
    @GetMapping(value = "/traque/naive", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<Position> naive() {
        return Flux.generate(() -> 0L, (numero, sortie) -> {
            attendre();
            sortie.next(position(numero));
            return numero + 1;
        });
    }

    static Position position(long numero) {
        return new Position(numero,
                (int) (250 + 200 * Math.cos(numero / 20.0)),
                (int) (150 + 100 * Math.sin(numero / 13.0)));
    }

    private static void attendre() {
        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
