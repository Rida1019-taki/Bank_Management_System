package org.example;

import org.apache.poi.ss.usermodel.*;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;


public class Bank {
    private String nomDeBank;
    private String adress;
    private List<Client> client;
    private List<Account> account;
    static Scanner scanner = new Scanner(System.in);

    public Bank(String nomDeBank, String adress) {
        this.nomDeBank = nomDeBank;
        this.adress = adress;
        this.client = new ArrayList<>();
        this.account = new ArrayList<>();
    }

    public String getNomDeBank() {
        return nomDeBank;
    }

    public void setNomDeBank(String nomDeBank) {
        this.nomDeBank = nomDeBank;
    }

    public String getAdress() {
        return adress;
    }

    public void setAdress(String adress) {
        this.adress = adress;
    }

    public List<Client> getClient() {
        return client;
    }

    public void setClient(List<Client> client) {
        this.client = client;
    }

    public List<Account> getAccount() {
        return account;
    }

    public void setAccount(List<Account> account) {
        this.account = account;
    }

    public void AfficherLesComptes(){
        if (account.isEmpty()){
            System.out.println("Aucun Compte bancaire.");
        }
        for (Account a : account){
            System.out.println("Numéro de compte :" + a.getNbAccount() +
                    " | solde : " + a.getSolde() + " | Type De Compte : " + a.getTypeCompte());
        }
    }
    public void AjouterClient(Client c){
        if (c != null) {
            client.add(c);
            System.out.println("Ajouter avec success.");
        }else{
            System.out.println("Saisir les donnes.");
        }
    }

    public void CreationDeCompteBancaire(Account compte) {
        account.add(compte);
    }

    public void consulterSolde(String numeroCompte) {
        for (Account c : account) {
            if (c.getNbAccount().equals(numeroCompte)) {
                System.out.println("Solde: " + c.getSolde());
                return;
            }
        }
        System.out.println("Compte introuvable !");
    }

    public Client getClientByNumero(int numeroClient) {
        for (Client c : client) {
            if (c.getNbClient() == numeroClient) {
                return c;
            }
        }
        return null;
    }


    public void Deposer(int accNum, double montant) {
        for (Account a : account) {
            if (a.getNbAccount().equals(accNum)) {
                if (montant > 0){
                    double nouveauSolde = a.getSolde() + montant;
                    a.setSolde(nouveauSolde);
                    System.out.println("Deposer Avec Success.");
                    System.out.println("Nouveau solde : " + a.getSolde());
                }else {
                    System.out.println("Dépôt réussi.");
                }
            }else {
                System.out.println("Account n'est pas exists");
            }
            return;
        }

    }
    public void Retrait(int accNum, double montant) {
        for (Account a : account) {
            if (a.getNbAccount().equals(accNum)) {
                if (montant > 0 && montant < a.getSolde()){
                    double nouveauSolde = a.getSolde() - montant;
                    a.setSolde(nouveauSolde);
                    System.out.println("Retrait Avec Success.");
                    System.out.println("Nouveau solde : " + a.getSolde());
                }else {
                    System.out.println("Retrait reussi.");
                }
            }else {
                System.out.println("Account n'est pas exists");
            }
            return;
        }

    }

    public void supprimerUnCompte() {
        System.out.println("------------------------");
        System.out.print("Donner le numero du compte : ");
        String numCompte = scanner.next();

        for (Account a : account) {
            if (numCompte.equals(a.getNbAccount())) {
                account.remove(a);
                System.out.println("Compte supprime avec succes.");
                return;
            }
        }

        System.out.println("Compte n'existe pas !");
    }

    public void creerCompteEpargne(String numeroCompte, double solde, Client client, double tauxInteret) {
        SavingsAccount compte = new SavingsAccount(numeroCompte, solde, client, tauxInteret);

        account.add(compte);

        System.out.println("Compte epargne cree avec succes pour le client " + client.getNomComplet());
    }

    public void exportExcel() {

        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("Comptes");
        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("Numero Compte");
        header.createCell(1).setCellValue("Nom");
        header.createCell(2).setCellValue("Prenom");
        header.createCell(3).setCellValue("Solde");

        int rowNum = 1;

        for (Account a : account) {
            Row row = sheet.createRow(rowNum++);

            row.createCell(0).setCellValue(a.getNbAccount());
            row.createCell(1).setCellValue(a.getClient().getNomComplet());
            row.createCell(3).setCellValue(a.getSolde());
        }

        try (FileOutputStream fos = new FileOutputStream("comptes.xlsx")) {
            workbook.write(fos);
        } catch (IOException e) {
            e.printStackTrace();
        }

        try {
            workbook.close();
        } catch (IOException e) {
            e.printStackTrace();
        }

        System.out.println("Export Excel terminé avec succès !");
    }

    public void TransferArgent(String numCompte , double montant , String numCompteDistination){
        if (montant <= 0){
            System.out.println("Donner un doit etre superieur 0.");
            return;
        }
        Account compte1 = null;
        Account compte2 = null;
        for (Account a : account){
            if (a.getNbAccount().equals(numCompte)){
                compte1 = a;
            }
            if (a.getNbAccount().equals(numCompteDistination)){
                compte2 = a;
            }
        }
        if (compte1 == null || compte2 == null){
            System.out.println("Les Comptes n'est pas exists.");
        }
        if (compte1.getSolde() < montant){
            System.out.println("Le montant superieur votre solde.");
        }
        compte1.setSolde(compte1.getSolde() - montant);
        compte2.setSolde(compte2.getSolde() + montant);
        System.out.println("Operation Success.");
    }
}


