package com.example.tp28;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class StudentServiceTest {

    private StudentService service;

    @BeforeEach
    void init() {
        service = new StudentService();
    }

    @Test
    @DisplayName("ajouter et lister conservent les etudiants")
    void ajouterEtLister() {
        service.ajouter(new Student(1, "El Fassi", "Yassine", "Genie Logiciel", 14.5));
        service.ajouter(new Student(2, "Bennani", "Salma", "Data Science", 17.0));

        List<Student> liste = service.lister();

        assertEquals(2, liste.size());
        assertEquals("Yassine", liste.get(0).getPrenom());
    }

    @Test
    @DisplayName("estAdmis verifie la moyenne")
    void estAdmis() {
        assertTrue(service.estAdmis(new Student(1, "Tazi", "Omar", "Reseaux", 10.0)));
        assertFalse(service.estAdmis(new Student(2, "Cherkaoui", "Nadia", "Reseaux", 8.5)));
    }

    @Test
    @DisplayName("rechercherParNom retrouve l etudiant ajoute")
    void rechercherParNom() {
        Student etudiant = new Student(3, "El Fassi", "Yassine", "Genie Logiciel", 14.5);
        service.ajouter(etudiant);

        assertEquals(etudiant, service.rechercherParNom(etudiant.getNom()));
        assertNull(service.rechercherParNom("Inconnu"));
    }

    @Test
    @DisplayName("moyenneClasse calcule la moyenne generale")
    void moyenneClasse() {
        service.ajouter(new Student(1, "El Fassi", "Yassine", "Genie Logiciel", 12.0));
        service.ajouter(new Student(2, "Bennani", "Salma", "Data Science", 16.0));

        assertEquals(14.0, service.moyenneClasse(), 0.001);
    }

    @Test
    @DisplayName("mention couvre les seuils")
    void mention() {
        assertEquals("Tres bien", service.mention(17));
        assertEquals("Bien", service.mention(15));
        assertEquals("Assez bien", service.mention(13));
        assertEquals("Passable", service.mention(10));
        assertEquals("Ajourne", service.mention(7));
    }

    @Test
    @DisplayName("afficherResume ne leve pas d erreur")
    void afficherResume() {
        service.ajouter(new Student(1, "El Fassi", "Yassine", "Genie Logiciel", 12.0));
        service.afficherResume();
        assertEquals(1, service.lister().size());
    }
}
