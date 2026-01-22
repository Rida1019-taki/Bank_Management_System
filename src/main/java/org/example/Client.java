package org.example;

public class Client extends Person {

    private int nbClient;

    public Client(String nomComplet, int nbClient ) {
        super(nomComplet);
        this.nbClient = nbClient;
    }

    public int getNbClient() {
        return nbClient;
    }
}
