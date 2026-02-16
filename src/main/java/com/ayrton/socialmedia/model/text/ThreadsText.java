package com.ayrton.socialmedia.model.text;

import com.ayrton.socialmedia.model.abstracts.TextPublication;
import java.util.ArrayList;
import java.util.List;

public class ThreadsText extends TextPublication {

    // 🔹 Attribut spécifique à ThreadsText
    private boolean isReply;

    public ThreadsText(String id, String author, String content, boolean isReply) {
        super(id, author, content, 300); // max 300 caractères
        this.isReply = isReply;
    }

    public boolean isReply() {
        return isReply;
    }

    public void setReply(boolean isReply) {
        this.isReply = isReply;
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

        // 🔹 Règle spécifique ThreadsText
        if (isReply && (getContent() == null || getContent().isEmpty()))
            errors.add("Une réponse (reply) doit contenir du texte.");

        return errors;
    }

    @Override
    public String toInfo() {
        return "Type: ThreadsText\n"
             + super.toInfo()
             + "\nIs Reply: " + isReply;
    }
}
