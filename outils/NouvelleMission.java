 import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Base64;
import java.util.regex.Pattern;

/**
 * Une mission toute prete, pour chaque essai. Se lance avec : java NouvelleMission.java
 * Publie une quete, la confie au chasseur 1, puis la termine (ce qui declenche le paiement).
 */
public class NouvelleMission {

    static final HttpClient CLIENT = HttpClient.newHttpClient();
    static final String GUILDE = "http://localhost:8080";
    static final String AUTH = "Basic " + Base64.getEncoder().encodeToString("userA:pass".getBytes());

    static HttpResponse<String> appeler(String verbe, String uri, String corps) throws Exception {
        var requete = HttpRequest.newBuilder(URI.create(GUILDE + uri))
                .header("Authorization", AUTH)
                .header("Content-Type", "application/json")
                .method(verbe, corps == null ? HttpRequest.BodyPublishers.noBody()
                        : HttpRequest.BodyPublishers.ofString(corps))
                .build();
        return CLIENT.send(requete, HttpResponse.BodyHandlers.ofString());
    }

    public static void main(String[] args) throws Exception {
        var publication = appeler("POST", "/api/quests", """
                {"title":"Mission","description":"essai","dangerLevel":1,"hunterType":"Mixte",
                 "experienceReward":1,"goldReward":50}""");
        var id = Pattern.compile("\"id\":(\\d+)").matcher(publication.body());
        if (publication.statusCode() != 201 || !id.find()) {
            System.out.println("Publication refusee : " + publication.statusCode() + " " + publication.body());
            return;
        }
        String quete = id.group(1);

        var affectation = appeler("POST", "/api/quests/" + quete + "/assignments", "{\"hunterId\":1}");
        if (affectation.statusCode() >= 300) {
            System.out.println("Affectation refusee : " + affectation.statusCode() + " " + affectation.body());
            return;
        }

        long debut = System.currentTimeMillis();
        var fin = appeler("PATCH", "/api/quests/" + quete + "/complete", null);
        System.out.println("Quete " + quete + " terminee : HTTP " + fin.statusCode()
                + " en " + (System.currentTimeMillis() - debut) + " ms " + fin.body());
    }
}
