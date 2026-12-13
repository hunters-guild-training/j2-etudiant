package com.hunters.guild.hunterGuild.exception;

import com.hunters.guild.hunterGuild.exception.custom.HunterNotFound;
import com.hunters.guild.hunterGuild.exception.custom.HunterUnavailable;
import com.hunters.guild.hunterGuild.exception.custom.TresorIndisponible;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.ErrorResponse;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.servlet.resource.NoResourceFoundException;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.ErrorResponseException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler({EntityNotFoundException.class, HunterNotFound.class})
    public ResponseEntity<ProblemDetail> notFound(RuntimeException ex) {
        return reponse(HttpStatus.NOT_FOUND, ex.getMessage());
    }

    @ExceptionHandler({IllegalArgumentException.class, HttpMessageNotReadableException.class,
            MethodArgumentTypeMismatchException.class})
    public ResponseEntity<ProblemDetail> mauvaiseRequete(Exception ex) {
        String detail = ex.getClass() == IllegalArgumentException.class ? ex.getMessage() : "Requete invalide";
        return reponse(HttpStatus.BAD_REQUEST, detail);
    }

    // Bloc 4, besoin 3 : dire quel champ est refusé
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ProblemDetail> invalide(MethodArgumentNotValidException ex) {
        String detail = ex.getBindingResult().getFieldErrors().stream()
                .map(e -> e.getField() + " : " + e.getDefaultMessage())
                .collect(Collectors.joining(" ; "));
        return reponse(HttpStatus.BAD_REQUEST, detail);
    }

    @ExceptionHandler({HunterUnavailable.class, IllegalStateException.class})
    public ResponseEntity<ProblemDetail> conflit(RuntimeException ex) {
        return reponse(HttpStatus.CONFLICT, ex.getMessage());
    }

    @ExceptionHandler(TresorIndisponible.class)
    public ResponseEntity<ProblemDetail> tresor(TresorIndisponible ex) {
        return reponse(HttpStatus.BAD_GATEWAY, ex.getMessage());
    }

    /** Laisse passer les erreurs que Spring a déjà décrites (version d'API inconnue, par exemple). */
    @ExceptionHandler(ErrorResponseException.class)
    public ResponseEntity<ProblemDetail> dejaDecrite(ErrorResponseException ex) {
        return ResponseEntity.status(ex.getStatusCode()).body(ex.getBody());
    }

    // Route ou verbe qui n'existe pas : 404 ou 405, pas une panne du serveur
    @ExceptionHandler({NoResourceFoundException.class, HttpRequestMethodNotSupportedException.class})
    public ResponseEntity<ProblemDetail> routeInconnue(Exception ex) {
        ErrorResponse erreur = (ErrorResponse) ex;
        return ResponseEntity.status(erreur.getStatusCode()).body(erreur.getBody());
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ProblemDetail> interne(Exception ex) {
        System.err.println("Erreur non gérée: " + ex);
        return reponse(HttpStatus.INTERNAL_SERVER_ERROR, "Une erreur interne est survenue");
    }

    private static ResponseEntity<ProblemDetail> reponse(HttpStatus statut, String detail) {
        return ResponseEntity.status(statut).body(ProblemDetail.forStatusAndDetail(statut, detail));
    }
}
