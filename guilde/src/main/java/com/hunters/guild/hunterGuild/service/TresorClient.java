package com.hunters.guild.hunterGuild.service;

import com.hunters.guild.hunterGuild.exception.custom.TresorIndisponible;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.http.client.JdkClientHttpRequestFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

import java.net.http.HttpClient;
import java.time.Duration;

/** Le client du Trésor royal. */
@Component
public class TresorClient {

    private static final Logger LOG = LoggerFactory.getLogger(TresorClient.class);
    private static final int ESSAIS = 3;

    private final RestClient tresor;
    private final boolean rappel;
    private final String urlDeRappel;

    public TresorClient(@Value("${tresor.url}") String url,
                        @Value("${tresor.rappel:false}") boolean rappel,
                        @Value("${guilde.url}") String urlGuilde) {
        // Bloc 9 : un délai maximal, pour ne plus attendre indéfiniment
        var factory = new JdkClientHttpRequestFactory(HttpClient.newBuilder()
                .version(HttpClient.Version.HTTP_1_1)
                .connectTimeout(Duration.ofSeconds(1)).build());
        factory.setReadTimeout(Duration.ofSeconds(2));
        this.tresor = RestClient.builder().requestFactory(factory).baseUrl(url).build();
        this.rappel = rappel;
        this.urlDeRappel = urlGuilde + "/api/webhooks/tresor";
    }

    public void payer(long queteId, int montant) {
        // Bloc 9 : la même clé à chaque essai, pour que le Trésor reconnaisse la même demande
        String cle = "quete-" + queteId;
        String corps = "{\"quete\":" + queteId + ",\"montant\":" + montant + "}";

        for (int essai = 1; essai <= ESSAIS; essai++) {
            try {
                var requete = tresor.post().uri("/paiements")
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("Idempotency-Key", cle);
                if (rappel) {
                    // Bloc 10 : le Trésor nous préviendra quand ce sera fait
                    requete = requete.header("Callback-Url", urlDeRappel);
                }
                requete.body(corps).retrieve().toBodilessEntity();
                return;
            } catch (RestClientException e) {
                LOG.warn("Paiement de la quête {} : essai {} sur {} échoué ({})", queteId, essai, ESSAIS, e.getClass().getSimpleName());
            }
        }
        throw new TresorIndisponible("Le Trésor ne répond pas pour la quête " + queteId);
    }
}
