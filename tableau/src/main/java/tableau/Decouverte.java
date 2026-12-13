package tableau;

import reactor.core.publisher.Flux;

import java.time.Duration;

/** Bloc 7 : le Flux tout seul, sans web ni Spring. Lancez la classe après chaque essai. */
public class Decouverte {
    public static void main(String[] args) {
        Flux<String> monstres = Flux.just("griffon", "goule", "stryge")
                .filter(m -> !m.equals("goule"))
                .map(String::toUpperCase);
        System.out.println("Le flux est décrit. Rien ne s'est passé.");

        // A VOUS (bloc 7), essai 1 : abonnez-vous (subscribe) et affichez chaque monstre.
        // A VOUS (bloc 7), essai 2 : abonnez un second lecteur. Que reçoit-il ?
        // A VOUS (bloc 7), essai 3 : des positions qui arrivent dans le temps,
        //     Flux.interval(Duration.ofMillis(100)).take(10) : abonnez-vous avec subscribe. Que voyez-vous ?
        // A VOUS (bloc 7), essai 4 : remplacez subscribe par doOnNext(...) puis blockLast(). Pourquoi ?
    }
}
