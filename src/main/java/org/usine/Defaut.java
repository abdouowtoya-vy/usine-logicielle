package org.usine;

/** Un défaut détecté sur la ligne de production (Andon). */
public record Defaut(String description, Gravite gravite) {

    /** Niveaux de gravité, du moins grave au plus grave. */
    public enum Gravite { MINEUR, MAJEUR, CRITIQUE }

    public Defaut {
        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("La description est obligatoire");
        }
        if (gravite == null) {
            throw new IllegalArgumentException("La gravité est obligatoire");
        }
    }
}
