package com.ayrton.socialmedia.model.longvideo;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import com.ayrton.socialmedia.model.abstracts.LongVideoPublication;

public class YouTubeLongVideo extends LongVideoPublication {

    // 🔹 Attribut spécifique UML
    private boolean hasAds;

    public YouTubeLongVideo(String id, String author, String content,
                            LocalDateTime createdAt, int duration,
                            int minLength, boolean hasAds) {
        super(id, author, content, createdAt, duration, minLength);
        this.hasAds = hasAds;
    }

    public boolean isHasAds() { return hasAds; }
    public void setHasAds(boolean hasAds) { this.hasAds = hasAds; }

    @Override
    public boolean isValid() {
        return getValidationErrors().isEmpty();
    }

    // 🔹 Validation complète incluant Publication + LongVideoPublication
    public List<String> getValidationErrors() {
        List<String> errors = new ArrayList<>();
        // Attributs de Publication
        if (getId() == null || getId().isEmpty())
            errors.add("L'ID est vide.");
        if (getAuthor() == null || getAuthor().isEmpty())
            errors.add("L'auteur est vide.");
        if (getContent() == null || getContent().isEmpty())
            errors.add("Le texte de la vidéo est vide.");
        if (getCreatedAt() == null)
            errors.add("La date de création est nulle.");
        // Attributs de LongVideoPublication
        if (getDuration() < getMinLength())
            errors.add("La durée est inférieure à la durée minimale requise pour un long video (" + getMinLength() + "s).");
        return errors;
    }

    @Override
    public String toInfo() {
        return super.toInfo() + "\nHas Ads: " + hasAds;
    }
}
