package tableau;

import reactor.core.publisher.Flux;
import reactor.core.scheduler.Schedulers;

import java.time.Duration;
import java.util.concurrent.atomic.AtomicLong;

/**
 * Bloc 9 : le griffon accélère. Une position par milliseconde, un afficheur qui met 20 ms à en traiter un.
 * Argument : rien, "jeter", "dernier" ou "attente".
 */
public class Deluge {
    public static void main(String[] args) {
        String strategie = args.length > 0 ? args[0] : "aucune";
        AtomicLong dernier = new AtomicLong();

        Flux<Long> source = Flux.interval(Duration.ofMillis(1));
        // A VOUS (bloc 9) : lancez d'abord tel quel. Puis, selon l'argument, appliquez à source :
        // jeter (onBackpressureDrop),
        // garder le dernier (onBackpressureLatest),
        // mettre en attente (onBackpressureBuffer).

        Long traites = source
                .publishOn(Schedulers.single(), 1)
                .doOnNext(numero -> {
                    dernier.set(numero);
                    afficher();
                })
                .take(Duration.ofSeconds(2))
                .count()
                .block();

        System.out.println(strategie + " : " + traites + " traites, dernier affiche : n° " + dernier.get()
                + " (environ 2000 emis)");
    }

    static void afficher() {
        try {
            Thread.sleep(20);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
