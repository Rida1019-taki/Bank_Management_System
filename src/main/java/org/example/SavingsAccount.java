package org.example;

public class SavingsAccount extends Account {
    private double tauxInteret;

    public SavingsAccount(String numeroCompte, double solde, Client client, double tauxInteret) {
        super(numeroCompte, solde, client);
        this.tauxInteret = tauxInteret;
    }

    @Override
    public String getTypeCompte() {
        return "Compte Epargne";
    }
}
