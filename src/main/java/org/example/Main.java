//package org.example;
//
//import java.util.InputMismatchException;
//import java.util.Scanner;
//
//public class Main {
//    static Scanner scanner = new Scanner(System.in);
//    static Bank bank = new Bank("E-BANK" , "Oued Zem , MA");
//
//
//
//    public static void menu() {
//        System.out.println("\n===== MENU PRINCIPAL =====");
//        System.out.println("1. Afficher les comptes.");
//        System.out.println("2. Ajouter un client.");
//        System.out.println("3. Cree un compte bancaire.");
//        System.out.println("4. Consulter le solde.");
//        System.out.println("5. Déposer de l’argent.");
//        System.out.println("6. Retirer de l’argent.");
//        System.out.println("7. Supprimer un compte.");
//        System.out.println("8. Compte épargne.");
//        System.out.println("9. Exporter les comptes vers Excel.");
//        System.out.println("0. Quitter.");
//        System.out.print("Entrez votre choix : ");
//    }
//    public static void main(String[] args){
//        String choice;
//        while (true){
//            menu();
//            choice = scanner.next();
//            switch (choice){
//                case "1":
//                    bank.AfficherLesComptes();
//                    break;
//                case "2":
//                    System.out.println("------------------------");
//                    System.out.println("ID Client :");
//                    int id = 0;
//                    boolean valide = false;
//
//                    while (!valide) {
//                        try {
//                            System.out.print("ID Client : ");
//                            id = scanner.nextInt();
//                            valide = true;
//                        } catch (InputMismatchException e) {
//                            System.out.println("Donner seulement les nombres.");
//                            scanner.nextLine();
//                        }
//                    }
//
//                    System.out.println("------------------------");
//                    String nom = "";
//                    do {
//                        System.out.print("Nom Client : ");
//                        nom = scanner.nextLine();
//                    } while (nom.isEmpty());
//                    scanner.nextLine();
//                    System.out.println("------------------------");
//                    int num = 0;
//                    boolean isTrue = false;
//                    try{
//                        System.out.println("Numero de Client :");
//                        num = scanner.nextInt();
//                        isTrue = true;
//                    }catch (InputMismatchException e) {
//                        System.out.println("Donner seulement les nombres.");
//                        scanner.nextLine();
//                    }
//                    scanner.nextLine();
//                    if (id > 0 && !nom.isEmpty() && num > 0) {
//                        Client c = new Client(id, nom, num);
//                        bank.AjouterClient(c);
//                    } else {
//                        System.out.println("Veuillez saisir des donnees valides.");
//                    }
//                    break;
//                case "3":
//                    System.out.println("------------------------");
//                    int nc = 0;
//                    try {
//                        System.out.print("Numero Client : ");
//                        nc = scanner.nextInt();
//                        scanner.nextLine();
//                        isTrue = true;
//                    }catch (InputMismatchException e) {
//                        System.out.println("Donner seulement les nombres.");
//                        scanner.nextLine();
//                    }
//
//                    Client cl = bank.getClientByNumero(nc);
//                    if (cl != null) {
//                        System.out.println("------------------------");
//                        int numCompte = 0;
//                        try {
//                            System.out.print("Numéro Compte : ");
//                            numCompte = scanner.nextInt();
//                            isTrue = true;
//                        }catch (InputMismatchException e) {
//                            System.out.println("Donner seulement les nombres.");
//                            scanner.nextLine();
//                        }
//
//                        System.out.println("------------------------");
//                        double solde = 0;
//
//                        try {
//                            System.out.print("Solde initial : ");
//                            solde = scanner.nextDouble();
//                        }catch (InputMismatchException e) {
//                            System.out.println("Donner seulement les nombres.");
//                            scanner.nextLine();
//                        }
//
//
//                        bank.CreationDeCompteBancaire(new Account(numCompte, solde, cl));
//                    } else {
//                        System.out.println("Client inexistant !");
//                    }
//
//                    break;
//                case "4":
//                    System.out.println("------------------------");
//
//                    System.out.print("Numero Compte : ");
//                    int ncpt = scanner.nextInt();
//                    bank.consulterSolde(ncpt);
//                    break;
//                case "5":
//                    System.out.println("------------------------");
//                    int numCompte = 0;
//                    try {
//                        System.out.println("Donner Numero Compte : ");
//                        numCompte = scanner.nextInt();
//                        isTrue = true;
//                    }catch (InputMismatchException e) {
//                        System.out.println("Donner seulement les nombres.");
//                        scanner.nextLine();
//                    }
//
//                    System.out.println("------------------------");
//                    double montant = 0;
//                    try {
//                        System.out.println("Donner Montant : ");
//                        montant = scanner.nextDouble();
//                        isTrue = true;
//                    }catch (InputMismatchException e) {
//                        System.out.println("Donner seulement les nombres.");
//                        scanner.nextLine();
//                    }
//
//                    bank.Deposer(numCompte , montant);
//                    break;
//                case "6":
//                    System.out.println("------------------------");
//                    int numCompteDeClient = 0;
//                    try {
//                        System.out.println("Donner Numero Compte : ");
//                        numCompteDeClient = scanner.nextInt();
//                        isTrue = true;
//                    }catch (InputMismatchException e) {
//                        System.out.println("Donner seulement les nombres.");
//                        scanner.nextLine();
//                    }
//
//                    System.out.println("------------------------");
//                    double montantDeLargent = 0;
//                    try {
//                        System.out.println("Donner Montant : ");
//                        montantDeLargent = scanner.nextDouble();
//                        isTrue = true;
//                    }catch (InputMismatchException e) {
//                        System.out.println("Donner seulement les nombres.");
//                        scanner.nextLine();
//                    }
//
//                    bank.Retrait(numCompteDeClient , montantDeLargent);
//                    break;
//                case "7":
//                    bank.supprimerUnCompte();
//                    break;
//                case "8":
//                    System.out.println("------------------------");
//                    System.out.print("Numero Client : ");
//                    int nce = scanner.nextInt();
//                    scanner.nextLine();
//                    Client clientE = bank.getClientByNumero(nce);
//                    if (clientE != null) {
//                        System.out.println("------------------------");
//                        System.out.print("Numero Compte : ");
//                        int numE = scanner.nextInt();
//                        System.out.println("------------------------");
//                        System.out.print("Solde initial : ");
//                        double soldeE = scanner.nextDouble();
//                        scanner.nextLine();
//                        System.out.println("------------------------");
//                        System.out.print("Taux d'interet (ex: 0.03) : ");
//                        double taux = scanner.nextDouble();
//                        scanner.nextLine();
//
//                        bank.creerCompteEpargne(numE, soldeE, clientE, taux);
//                        System.out.println("Compte epargne cree ! ");
//                    } else {
//                        System.out.println("Client introuvable !");
//                    }
//                    break;
//                case "9":
//                    bank.exportExcel();
//                    break;
//
//                case "0":
//                    return;
//                default:
//                    System.out.println("Choix invalide.");
//            }
//        }
//    }
//}

package org.example;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    static Scanner scanner = new Scanner(System.in);
    static Bank bank = new Bank("E-BANK", "Oued Zem , MA");

    // ====== MÉTHODES UTILES ======

    public static int readIntSafe(String message) {
        int value;
        while (true) {
            try {
                System.out.print(message);
                value = scanner.nextInt();
                scanner.nextLine(); // nettoyer buffer
                return value;
            } catch (InputMismatchException e) {
                System.out.println("❌ Donner seulement les nombres.");
                scanner.nextLine();
            }
        }
    }

    public static double readDoubleSafe(String message) {
        double value;
        while (true) {
            try {
                System.out.print(message);
                value = scanner.nextDouble();
                scanner.nextLine();
                return value;
            } catch (InputMismatchException e) {
                System.out.println("❌ Donner seulement les nombres.");
                scanner.nextLine();
            }
        }
    }

    public static String readStringSafe(String message) {
        String value;
        do {
            System.out.print(message);
            value = scanner.nextLine();
        } while (value.isEmpty());
        return value;
    }

    // ====== MENU ======

    public static void menu() {
        System.out.println("\n===== MENU PRINCIPAL =====");
        System.out.println("1. Afficher les comptes.");
        System.out.println("2. Ajouter un client.");
        System.out.println("3. Créer un compte bancaire.");
        System.out.println("4. Consulter le solde.");
        System.out.println("5. Déposer de l’argent.");
        System.out.println("6. Retirer de l’argent.");
        System.out.println("7. Supprimer un compte.");
        System.out.println("8. Compte épargne.");
        System.out.println("9. Exporter les comptes vers Excel.");
        System.out.println("0. Quitter.");
        System.out.print("Votre choix : ");
    }

    // ====== MAIN ======

    public static void main(String[] args) {

        String choice;

        while (true) {
            menu();
            choice = scanner.nextLine();

            switch (choice) {

                case "1":
                    bank.AfficherLesComptes();
                    break;

                case "2":
                    String nom = readStringSafe("Nom Client : ");
                    int numClient = readIntSafe("Numero Client : ");
                    bank.AjouterClient(new Client(nom , numClient));
                    break;

                case "3":
                    int nc = readIntSafe("Numero Client : ");
                    Client cl = bank.getClientByNumero(nc);

                    if (cl != null) {
                        String numCompte = readStringSafe("Numero Compte : ");
                        double solde = readDoubleSafe("Solde initial : ");

                        bank.CreationDeCompteBancaire(
                                new Account(numCompte, solde, cl)
                        );
                    } else {
                        System.out.println("❌ Client inexistant !");
                    }

                    break;

                case "4":
                    String ncpt = readStringSafe("Numero Compte : ");
                    bank.consulterSolde(ncpt);
                    break;

                case "5":
                    String numDep = readStringSafe("Numero Compte : ");
                    double montantDep = readDoubleSafe("Montant : ");
                    bank.Deposer(Integer.parseInt(numDep), montantDep);
                    break;

                case "6":
                    String numRet = readStringSafe("Numero Compte : ");
                    double montantRet = readDoubleSafe("Montant : ");
                    bank.Retrait(Integer.parseInt(numRet), montantRet);
                    break;

                case "7":
                    bank.supprimerUnCompte();
                    break;

                case "8":
                    int nce = readIntSafe("Numero Client : ");
                    Client ce = bank.getClientByNumero(nce);

                    if (ce != null) {
                        String numE = readStringSafe("Numero Compte : ");
                        double soldeE = readDoubleSafe("Solde initial : ");
                        double taux = readDoubleSafe("Taux d'interet : ");

                        bank.creerCompteEpargne(numE, soldeE, ce, taux);
                        System.out.println("✅ Compte épargne créé !");
                    } else {
                        System.out.println("❌ Client introuvable !");
                    }
                    break;

                case "9":
                    System.out.println("------------------------");
                    String source = readStringSafe("Numéro compte source : ");
                    String destination = readStringSafe("Numéro compte destination : ");
                    double montant = readDoubleSafe("Montant à transférer : ");

                    bank.TransferArgent(source , montant , destination);

                    break;
                case "10":
                    bank.exportExcel();
                    break;

                case "0":
                    System.out.println("Au revoir 👋");
                    return;

                default:
                    System.out.println("❌ Choix invalide !");
            }
        }
    }
}
