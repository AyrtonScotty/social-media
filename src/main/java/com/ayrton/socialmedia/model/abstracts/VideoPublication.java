package com.ayrton.socialmedia.model.abstracts;

import java.time.LocalDateTime;

/**
 * Classe abstraite pour toutes les publications vidéo.
 * Contient les attributs communs aux vidéos.
 */
public abstract class VideoPublication extends Publication {

    private int duration; // durée en secondes

    public VideoPublication(String id, String author, String content, LocalDateTime createdAt, int duration) {
        super(id, author, content, createdAt);
        this.duration = duration;
    }

    // Getter et Setter
    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    @Override
    public String toInfo() {
        return super.toInfo() + "\nDuration: " + duration + " seconds";
    }

    @Override
    public abstract boolean isValid();
}
