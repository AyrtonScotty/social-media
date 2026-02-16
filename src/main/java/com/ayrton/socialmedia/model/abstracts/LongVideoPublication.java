package com.ayrton.socialmedia.model.abstracts;

import java.time.LocalDateTime;

/**
 * Classe abstraite pour toutes les vidéos longues.
 * Contient les attributs et comportements communs.
 */
public abstract class LongVideoPublication extends VideoPublication {

    // Attribut spécifique aux vidéos longues
    private int minLength; // longueur minimale en secondes

    // Constructeur
    public LongVideoPublication(String id, String author, String content,
                                LocalDateTime createdAt, int duration, int minLength) {
        super(id, author, content, createdAt, duration);
        this.minLength = minLength;
    }

    // Getter et Setter pour minLength
    public int getMinLength() {
        return minLength;
    }

    public void setMinLength(int minLength) {
        this.minLength = minLength;
    }

    // Méthode protégée pour la validation des vidéos longues
    protected boolean validateLongVideo() {
        return getDuration() >= minLength; // doit respecter la longueur minimale
    }

    // Méthode protégée pour validation commune (depuis VideoPublication)
    protected boolean validateVideoCommon() {
        return getContent() != null && !getContent().isEmpty() && getDuration() > 0;
    }
}
