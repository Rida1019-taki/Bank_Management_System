package org.example;

public class Account {
    private String nbAccount;
    private double solde;
    private Client client;

    public Account(String nbAccount, double solde, Client client) {
        this.nbAccount = nbAccount;
        this.solde = solde;
        this.client = client;
    }

    public String getNbAccount() {
        return nbAccount;
    }

    public void setNbAccount(String nbAccount) {
        this.nbAccount = nbAccount;
    }

    public double getSolde() {
        return solde;
    }

    public void setSolde(double solde) {
        this.solde = solde;
    }

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    public String getTypeCompte() {
        return "Compte Courant";
    }
}
