package org.usine;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Ligne de production : on la stoppe (Andon) dès qu'un défaut critique apparaît. */
public class LigneDeProduction {

    private final List<Defaut> defauts = new ArrayList<>();
    private int piecesProduites;
    private boolean arretee;

    public void produire(int nombre) {
        if (nombre <= 0) {
            throw new IllegalArgumentException("Le nombre de pièces doit être positif");
        }
        if (arretee) {
            throw new IllegalStateException("La ligne est arrêtée (Andon)");
        }
        piecesProduites += nombre;
    }

    public void signaler(Defaut defaut) {
        if (defaut == null) {
            throw new IllegalArgumentException("Le défaut est obligatoire");
        }
        defauts.add(defaut);
        if (defaut.gravite() == Defaut.Gravite.CRITIQUE) {
            arretee = true;
        }
    }

    /** Relance la ligne une fois la cause racine corrigée. */
    public void redemarrer() {
        arretee = false;
    }

    public boolean estArretee() {
        return arretee;
    }

    public int piecesProduites() {
        return piecesProduites;
    }

    public List<Defaut> defauts() {
        return Collections.unmodifiableList(defauts);
    }

    /** Taux de qualité en pourcentage : pièces sans défaut / pièces produites. */
    public double tauxQualite() {
        if (piecesProduites == 0) {
            return 100.0;
        }
        int bonnes = Math.max(0, piecesProduites - defauts.size());
        return 100.0 * bonnes / piecesProduites;
    }
}
