package com.ayrton.socialmedia.model.video;

import com.ayrton.socialmedia.model.abstracts.VideoPublication;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class FacebookVideo extends VideoPublication {

    // 🔹 Attribut spécifique
    private boolean hasCaption;

    public FacebookVideo(String id, String author, String content, LocalDateTime createdAt, int duration, boolean hasCaption) {
        super(id, author, content, createdAt, duration);
        this.hasCaption = hasCaption;
    }

    public boolean isHasCaption() { return hasCaption; }
    public void setHasCaption(boolean hasCaption) { this.hasCaption = hasCaption; }

    // 🔹 Validation complète
    @Override
    public boolean isValid() {
        return getValidationErrors().isEmpty();
    }

    @Override
    public List<String> getValidationErrors() {
        List<String> errors = new ArrayList<>();

        // ✅ Validation des attributs communs via Publication
        errors.addAll(super.getValidationErrors());

        // ✅ Validation spécifique VideoPublication
        if (getDuration() <= 0 || getDuration() > 600) {
            errors.add("La durée doit être entre 1 et 600 secondes.");
        }

        // 🔹 Validation spécifique FacebookVideo
        // Par exemple, on peut exiger que les vidéos aient une légende si nécessaire
        if (!hasCaption) {
            errors.add("FacebookVideo doit avoir une légende (caption).");
        }

        return errors;
    }

    @Override
    public String toInfo() {
        return super.toInfo() + "\nHas Caption: " + hasCaption;
    }
}
