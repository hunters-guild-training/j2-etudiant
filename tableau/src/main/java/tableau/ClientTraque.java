package tableau;

import org.springframework.web.reactive.function.client.WebClient;

/** Bloc 8 : un chasseur sans navigateur. Il suit vingt positions puis s'en va. TableauApp doit tourner. */
public class ClientTraque {
    public static void main(String[] args) {
        WebClient serveur = WebClient.create("http://localhost:" + System.getProperty("port", "8082"));

        // A VOUS (bloc 8) : appeler GET /traque/flux, lire les positions au fil de l'eau (bodyToFlux),
        // n'en garder que vingt (take), les afficher, et attendre la fin (blockLast).
    }
}
