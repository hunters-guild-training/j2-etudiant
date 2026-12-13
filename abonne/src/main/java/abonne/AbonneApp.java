package abonne;

import org.springframework.amqp.core.FanoutExchange;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

/** Le même programme sert de chronique, de bestiaire ou de statistiques : seul son nom change. */
@SpringBootApplication
public class AbonneApp {

    @Value("${abonne.nom}")
    private String nom;

    public static void main(String[] args) {
        SpringApplication.run(AbonneApp.class, args);
    }

    /** Fourni : les messages arrivent en JSON. */
    @Bean
    MessageConverter enJson() {
        return new JacksonJsonMessageConverter();
    }

    @Bean
    FanoutExchange quetesTerminees() {
        return new FanoutExchange("quete.terminee");
    }

    // A VOUS (bloc 4)
    // 1. De quoi cet abonne a-t-il besoin pour recevoir SA copie ?
    // 2. Le relier a l'exchange ci-dessus (BindingBuilder.bind()).
    // 3. Declarer votre copie du contrat : record QueteTerminee (quete, titre).
    // 4. Reagir a chaque evenement (@RabbitListener) en affichant son nom et la quete.
}
