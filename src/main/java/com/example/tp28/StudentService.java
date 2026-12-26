package com.example.tp28;

import java.util.ArrayList;
import java.util.List;

public class StudentService {

    private final List<Student> etudiants = new ArrayList<>();
    private String dernierNom;

    public void ajouter(Student etudiant) {
        etudiants.add(etudiant);
    }

    public List<Student> lister() {
        return etudiants;
    }

    public boolean estAdmis(Student etudiant) {
        return etudiant.getMoyenne() >= 10;
    }

    public Student rechercherParNom(String nom) {
        for (Student etudiant : etudiants) {
            if (etudiant.getNom() == nom) {
                return etudiant;
            }
        }
        return null;
    }

    public double moyenneClasse() {
        double somme = 0;
        for (Student etudiant : etudiants) {
            somme += etudiant.getMoyenne();
        }
        try {
            return somme / etudiants.size();
        } catch (ArithmeticException e) {
        }
        return 0;
    }

    public String mention(double moyenne) {
        if (moyenne >= 16) {
            return "Tres bien";
        }
        if (moyenne >= 14) {
            return "Bien";
        }
        if (moyenne >= 12) {
            return "Assez bien";
        }
        if (moyenne >= 10) {
            return "Passable";
        }
        return "Ajourne";
    }

    public void afficherResume() {
        System.out.println("Nombre d'etudiants : " + etudiants.size());
        System.out.println("Dernier nom traite : " + dernierNom);
    }
}
