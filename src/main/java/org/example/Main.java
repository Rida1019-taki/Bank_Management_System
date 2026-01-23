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

//    cette funtion pour eveter la repetion du code et pour optimiser le code et le role du code lecture seulement les nombres integer.
    public static int LectureValeurInt(String message) {
        int value;
        while (true) {
            try {
                System.out.print(message);
                value = scanner.nextInt();
                scanner.nextLine();
                return value;
            } catch (InputMismatchException e) {
                System.out.println("Donner seulement les nombres.");
                scanner.nextLine();
            }
        }
    }

//    cette funtion pour eveter la repetion du code et pour optimiser le code et le role du code lecture seulement les nombres double.
    public static double LectureValeurDouble(String message) {
        double value;
        while (true) {
            try {
                System.out.print(message);
                value = scanner.nextDouble();
                scanner.nextLine();
                return value;
            } catch (InputMismatchException e) {
                System.out.println("Donner seulement les nombres.");
                scanner.nextLine();
            }
        }
    }

    //    cette funtion pour eveter la repetion du code et pour optimiser le code et le role du code lecture seulement les caracter
    public static String LectureValeurString(String message) {
        String value;
        do {
            System.out.print(message);
            value = scanner.nextLine();
        } while (value.isEmpty());
        return value;
    }

//  menu pour utilise les fontions du projet.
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
        System.out.println("9. Transerfer l'argent.");
        System.out.println("10. Exporter les comptes vers Excel.");
        System.out.println("0. Quitter.");
        System.out.print("Votre choix : ");
    }

//  utiliser la fonction main() pour executer le code.
    public static void main(String[] args) {

        String choice;
//  utilisation de while() pour repeter l'affichage de menu jusqu'a saisir un nombre de case exists.
        while (true) {
            menu();
            choice = scanner.nextLine();

            switch (choice) {
//  case 1 pour afficher les comptes bancaires.
                case "1":
                    bank.AfficherLesComptes();
                    break;
//  case 2 pour ajouter un client.
                case "2":
                    String nom = LectureValeurString("Nom Client : ");
                    int numClient = LectureValeurInt("Numero Client : ");
                    bank.AjouterClient(new Client(nom , numClient));
                    break;
//  case 3 pour cree un comptes bancaires.
                case "3":
                    int nc = LectureValeurInt("Numero Client : ");
                    Client cl = bank.getClientByNumero(nc);

                    if (cl != null) {
                        String numCompte = LectureValeurString("Numero Compte : ");
                        double solde = LectureValeurDouble("Solde initial : ");

                        bank.CreationDeCompteBancaire(
                                new Account(numCompte, solde, cl)
                        );
                    } else {
                        System.out.println("Client inexistant !");
                    }
                    break;
//  case 4 pour regarder le solde.
                case "4":
                    String ncpt = LectureValeurString("Numero Compte : ");
                    bank.consulterSolde(ncpt);
                    break;
//  case 5 deposer l'argent.
                case "5":
                    String numDep = LectureValeurString("Numero Compte : ");
                    double montantDep = LectureValeurDouble("Montant : ");
                    bank.Deposer(numDep, montantDep);
                    break;
//  case 6 pour retrait l'argent.
                case "6":
                    String numRet = LectureValeurString("Numero Compte : ");
                    double montantRet = LectureValeurDouble("Montant : ");
                    bank.Retrait(numRet, montantRet);
                    break;
//  case 7 pour supprimer un compte bancaire.
                case "7":
                    bank.supprimerUnCompte();
                    break;
//  case 8 pour cree un compte epargne.
                case "8":
                    int nce = LectureValeurInt("Numero Client : ");
                    Client ce = bank.getClientByNumero(nce);

                    if (ce != null) {
                        String numE = LectureValeurString("Numero Compte : ");
                        double soldeE = LectureValeurDouble("Solde initial : ");
                        double taux = LectureValeurDouble("Taux d'interet : ");

                        bank.creerCompteEpargne(numE, soldeE, ce, taux);
                        System.out.println("Compte epargne cree !");
                    } else {
                        System.out.println("Client introuvable !");
                    }
                    break;
//  case 9 pour transefer l'argent.
                case "9":
                    System.out.println("------------------------");
                    String source = LectureValeurString("Numero compte source : ");
                    String destination = LectureValeurString("Numero compte destination : ");
                    double montant = LectureValeurDouble("Montant à transférer : ");

                    bank.TransferArgent(source , montant , destination);
                    break;
//  case 10 pour exporter les donnes fichier excel.
                case "10":
                    bank.exportExcel();
                    break;
//  case 0 pour fin de boucle while().
                case "0":
                    System.out.println("Au revoir");
                    return;
//  default pour cree un chois n'est pas exists dans menu.
                default:
                    System.out.println("Choix invalide !");
            }
        }
    }
}
