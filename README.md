# La guilde, jour 2 : des satellites autour de votre application

## Avant de venir

    docker pull rabbitmq:4-management

Puis, dans `guilde`, `tresor`, `abonne` et `tableau` : `./mvnw -q -DskipTests package`.
Sous Windows PowerShell : `.\mvnw.cmd -q -DskipTests package`.

## Le broker

    docker compose up -d

Docker dans WSL (sans Docker Desktop) : `wsl docker compose up -d`, et gardez une fenetre WSL ouverte.

Console : http://localhost:15672 (utilisateur `guest`, mot de passe `guest`, acceptes en local seulement).

## Les programmes

| Dossier | Role | Lancement | Port |
|---|---|---|---|
| `guilde` | **Votre application d'hier**, au centre | `./mvnw spring-boot:run` | 8080 |
| `tresor` | Satellite : il paie | `./mvnw spring-boot:run` | aucun |
| `abonne` | Satellites : chronique, bestiaire, royaume voisin | `./mvnw spring-boot:run -Dspring-boot.run.arguments=--abonne.nom=bestiaire` | aucun |
| `tableau` | Satellite : la traque du griffon et la taverne | `./mvnw spring-boot:run` | 8082 |

`guilde` est la version corrigee du jour 1 : tout le monde repart du meme point.

## Declencher

    java outils/NouvelleMission.java

Publie une quete, la confie, la termine. Les essais particuliers (ordre refuse, ordre en double,
contrat modifie, rafale) sont sous `/api/essais`, dans Swagger : http://localhost:8080/swagger-ui.html

Page de la traque : http://localhost:8082/traque.html (la taverne : http://localhost:8082/taverne.html)

Dans `tableau`, en plus de l'application : `Decouverte` (bloc 7), `ClientTraque` et `Foule` (bloc 8),
`Deluge` (bloc 9). `Foule` prend l'argument `flux` ou `naive`. Apres un essai `naive`, redemarrez
l'application si la page ne bouge plus.

`abonne` s'arrete aussitot lance tant qu'il n'ecoute rien : c'est normal au depart.

Les messages voyagent en JSON. Chaque programme ecrit **sa propre copie** du contrat : ils ne partagent
aucun code.

Les endroits a completer sont marques `A VOUS`, avec le numero du bloc.

## Avec IntelliJ

Ouvrez chaque projet (`guilde`, `tresor`, `abonne`, `tableau`) separement, ou faites un clic droit sur son `pom.xml`,
puis **Add as Maven Project**. Sans cela, IntelliJ ne connait pas les dependances.

Arretez le `Tresor.java` d hier (port 8090) avant de commencer : le satellite `tresor` d aujourd hui est un autre programme.
