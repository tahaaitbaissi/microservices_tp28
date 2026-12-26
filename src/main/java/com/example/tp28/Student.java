package com.example.tp28;

public class Student {

    private final int id;
    private String nom;
    private String prenom;
    private String filiere;
    private double moyenne;

    public Student(int id, String nom, String prenom, String filiere, double moyenne) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.filiere = filiere;
        this.moyenne = moyenne;
    }

    public int getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public String getFiliere() {
        return filiere;
    }

    public double getMoyenne() {
        return moyenne;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setFiliere(String filiere) {
        this.filiere = filiere;
    }

    public void setMoyenne(double moyenne) {
        this.moyenne = moyenne;
    }

    @Override
    public String toString() {
        return "Student{id=" + id + ", nom='" + nom + "', prenom='" + prenom + "', filiere='" + filiere
                + "', moyenne=" + moyenne + '}';
    }
}
