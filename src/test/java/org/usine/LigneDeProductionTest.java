package org.usine;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class LigneDeProductionTest {

    private LigneDeProduction ligne;

    @BeforeEach
    void init() {
        ligne = new LigneDeProduction();
    }

    @Test
    void produitDesPieces() {
        ligne.produire(10);
        ligne.produire(5);
        assertEquals(15, ligne.piecesProduites());
    }

    @Test
    void refuseUnNombreNonPositif() {
        assertThrows(IllegalArgumentException.class, () -> ligne.produire(0));
        assertThrows(IllegalArgumentException.class, () -> ligne.produire(-3));
    }

    @Test
    void defautMineurNArretePasLaLigne() {
        ligne.signaler(new Defaut("Rayure", Defaut.Gravite.MINEUR));
        assertFalse(ligne.estArretee());
        assertEquals(1, ligne.defauts().size());
    }

    @Test
    void defautCritiqueArreteLaLigne() {
        ligne.signaler(new Defaut("Soudure cassée", Defaut.Gravite.CRITIQUE));
        assertTrue(ligne.estArretee());
        assertThrows(IllegalStateException.class, () -> ligne.produire(1));
    }

    @Test
    void redemarrerRelanceLaLigne() {
        ligne.signaler(new Defaut("Soudure cassée", Defaut.Gravite.CRITIQUE));
        ligne.redemarrer();
        assertFalse(ligne.estArretee());
        ligne.produire(2);
        assertEquals(2, ligne.piecesProduites());
    }

    @Test
    void refuseUnDefautNul() {
        assertThrows(IllegalArgumentException.class, () -> ligne.signaler(null));
    }

    @Test
    void qualiteParfaiteSansProduction() {
        assertEquals(100.0, ligne.tauxQualite());
    }

    @Test
    void calculeLeTauxDeQualite() {
        ligne.produire(10);
        ligne.signaler(new Defaut("Rayure", Defaut.Gravite.MINEUR));
        ligne.signaler(new Defaut("Bosse", Defaut.Gravite.MAJEUR));
        assertEquals(80.0, ligne.tauxQualite(), 0.001);
    }

    @Test
    void qualiteJamaisNegative() {
        ligne.produire(1);
        ligne.signaler(new Defaut("A", Defaut.Gravite.MINEUR));
        ligne.signaler(new Defaut("B", Defaut.Gravite.MINEUR));
        assertEquals(0.0, ligne.tauxQualite(), 0.001);
    }

    @Test
    void listeDesDefautsNonModifiable() {
        assertThrows(UnsupportedOperationException.class,
                () -> ligne.defauts().add(new Defaut("X", Defaut.Gravite.MINEUR)));
    }
}
