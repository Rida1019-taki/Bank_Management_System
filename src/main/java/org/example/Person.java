package org.example;

public class Person {
    private int identifiant;
    private static int compteur = 1;
    private String nomComplet;

    public Person(String nomComplet) {
        this.nomComplet = nomComplet;
        this.identifiant = compteur;
        compteur++;
    }

    public String getNomComplet() {
        return nomComplet;
    }

    public void setNomComplet(String nomComplet) {
        this.nomComplet = nomComplet;
    }

    public int getIdentifiant() {
        return identifiant;
    }

    public void setIdentifiant(int identifiant) {
        this.identifiant = identifiant;
    }

}
