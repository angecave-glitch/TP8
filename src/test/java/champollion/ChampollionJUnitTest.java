package champollion;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import java.time.LocalDate;

public class ChampollionJUnitTest {

    Enseignant untel;
    UE uml, java;
    Salle salle;

    @BeforeEach
    public void setUp() {
        untel = new Enseignant("untel", "untel@gmail.com");
        uml = new UE("UML");
        java = new UE("Programmation en java");
        salle = new Salle("A101", 30);
    }

    @Test
    public void testNouvelEnseignantSansService() {
        assertEquals(0, untel.heuresPrevues(),
                "Un nouvel enseignant doit avoir 0 heures prévues");
    }

    @Test
    public void testAjouteHeures() {
        untel.ajouteEnseignement(uml, 0, 10, 0);

        assertEquals(10, untel.heuresPrevuesPourUE(uml),
                "L'enseignant doit maintenant avoir 10 heures prévues pour l'UE 'uml'");

        untel.ajouteEnseignement(uml, 0, 20, 0);

        assertEquals(30, untel.heuresPrevuesPourUE(uml),
                "L'enseignant doit maintenant avoir 30 heures prévues pour l'UE 'uml'");
    }

    @Test
    public void testHeuresPrevues() {
        untel.ajouteEnseignement(uml, 10, 20, 20);
        untel.ajouteEnseignement(java, 1, 0, 0);

        assertEquals(52, untel.heuresPrevues());
    }

    @Test
    public void testHeuresPrevuesPourUE() {
        untel.ajouteEnseignement(uml, 10, 20, 3);

        assertEquals(37, untel.heuresPrevuesPourUE(uml));
        assertEquals(0, untel.heuresPrevuesPourUE(java));
    }

    @Test
    public void testSousService() {
        untel.ajouteEnseignement(uml, 0, 191, 0);
        assertTrue(untel.enSousService());

        untel.ajouteEnseignement(uml, 0, 1, 0);
        assertFalse(untel.enSousService());

        untel.ajouteEnseignement(uml, 0, 1, 0);
        assertFalse(untel.enSousService());
    }

    @Test
    public void testResteAPlanifier() {
        untel.ajouteEnseignement(uml, 10, 20, 30);

        assertEquals(10, untel.resteAPlanifier(uml, TypeIntervention.CM));
        assertEquals(20, untel.resteAPlanifier(uml, TypeIntervention.TD));
        assertEquals(30, untel.resteAPlanifier(uml, TypeIntervention.TP));

        assertEquals(0, untel.resteAPlanifier(java, TypeIntervention.TD));

        Intervention inter = new Intervention(
                LocalDate.of(2027, 1, 10),
                2, 10, salle, uml, untel, TypeIntervention.TD);

        untel.ajouteIntervention(inter);
        untel.ajouteEnseignement(java, 0, 10, 0);

        assertEquals(18, untel.resteAPlanifier(uml, TypeIntervention.TD));
        assertEquals(10, untel.resteAPlanifier(uml, TypeIntervention.CM));
        assertEquals(10, untel.resteAPlanifier(java, TypeIntervention.TD));
    }

    @Test
    public void testAjouteIntervention() {
        untel.ajouteEnseignement(uml, 0, 4, 0);

        Intervention inter1 = new Intervention(
                LocalDate.of(2027, 1, 10),
                2, 10, salle, uml, untel, TypeIntervention.TD);

        Intervention inter2 = new Intervention(
                LocalDate.of(2027, 1, 11),
                2, 10, salle, uml, untel, TypeIntervention.TD);

        untel.ajouteIntervention(inter1);
        assertEquals(2, untel.resteAPlanifier(uml, TypeIntervention.TD));

        untel.ajouteIntervention(inter2);
        assertEquals(0, untel.resteAPlanifier(uml, TypeIntervention.TD));

        inter1.annulee = true;
        assertEquals(2, untel.resteAPlanifier(uml, TypeIntervention.TD));
    }

    @Test
    public void testInterventionInvalide() {
        untel.ajouteEnseignement(uml, 0, 2, 0);

        Intervention inter = new Intervention(
                LocalDate.of(2027, 1, 10),
                3, 10, salle, uml, untel, TypeIntervention.TD);

        assertThrows(IllegalArgumentException.class, () -> {
            untel.ajouteIntervention(inter);
        });

        assertEquals(2, untel.resteAPlanifier(uml, TypeIntervention.TD));

        Enseignant autre = new Enseignant("Autre", "autre@gmail.com");

        Intervention inter2 = new Intervention(
                LocalDate.of(2027, 1, 10),
                1, 10, salle, uml, autre, TypeIntervention.TD);

        assertThrows(IllegalArgumentException.class, () -> {
            untel.ajouteIntervention(inter2);
        });
    }
}