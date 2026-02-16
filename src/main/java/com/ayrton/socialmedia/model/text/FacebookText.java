package com.ayrton.socialmedia.model.text;

import com.ayrton.socialmedia.model.abstracts.TextPublication;
import java.util.ArrayList;
import java.util.List;

public class FacebookText extends TextPublication {

    // 🔹 Attribut spécifique à FacebookText
    private boolean hasHashtags;

    public FacebookText(String id, String author, String content, boolean hasHashtags) {
        super(id, author, content, 500); // max 500 caractères
        this.hasHashtags = hasHashtags;
    }

    public boolean isHasHashtags() {
        return hasHashtags;
    }

    public void setHasHashtags(boolean hasHashtags) {
        this.hasHashtags = hasHashtags;
    }

    @Override
    public boolean isValid() {
        return getValidationErrors().isEmpty();
    }

    // 🔹 Validation complète (comme FacebookImage)
    public List<String> getValidationErrors() {
        List<String> errors = new ArrayList<>();

        // Vérification des attributs de Publication
        if (getId() == null || getId().isEmpty())
            errors.add("L'ID est vide.");
        if (getAuthor() == null || getAuthor().isEmpty())
            errors.add("L'auteur est vide.");
        if (getContent() == null || getContent().isEmpty())
            errors.add("Le texte est vide.");
        if (getCreatedAt() == null)
            errors.add("La date de création est nulle.");

        // Vérification des règles de TextPublication
        if (getContent() != null && getContent().length() > getMaxLength())
            errors.add("Le texte dépasse le nombre maximal de caractères (" + getMaxLength() + ").");

        // 🔹 Règle spécifique FacebookText
        if (!hasHashtags)
            errors.add("FacebookText doit contenir au moins un hashtag.");

        return errors;
    }

    @Override
    public String toInfo() {
        return "Type: FacebookText\n"
             + super.toInfo()
             + "\nHas Hashtags: " + hasHashtags;
    }
}
