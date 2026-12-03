package org.usine;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class DefautTest {

    @Test
    void creeUnDefautValide() {
        Defaut d = new Defaut("Rayure", Defaut.Gravite.MINEUR);
        assertEquals("Rayure", d.description());
        assertEquals(Defaut.Gravite.MINEUR, d.gravite());
    }

    @Test
    void refuseUneDescriptionNulle() {
        assertThrows(IllegalArgumentException.class, () -> new Defaut(null, Defaut.Gravite.MAJEUR));
    }

    @Test
    void refuseUneDescriptionVide() {
        assertThrows(IllegalArgumentException.class, () -> new Defaut("  ", Defaut.Gravite.MAJEUR));
    }

    @Test
    void refuseUneGraviteNulle() {
        assertThrows(IllegalArgumentException.class, () -> new Defaut("Fissure", null));
    }
}
