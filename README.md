<div align="center">

# 🏦 Bank Management System
### Modular Object-Oriented Banking Ledger & Financial Account Suite

[![Java](https://img.shields.io/badge/Java-17%2B-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://openjdk.org/)
[![Maven](https://img.shields.io/badge/Maven-Build-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)](https://maven.apache.org/)
[![OOP](https://img.shields.io/badge/Paradigm-OOP_%26_Polymorphism-brightgreen?style=for-the-badge)](#-system-architecture)
[![License](https://img.shields.io/badge/License-MIT-blue.svg?style=for-the-badge)](LICENSE)

<p align="center">
  A Maven-managed banking account management application implementing inheritance, encapsulation, polymorphic account types (Checking & Yield Savings), and transaction balance auditing in Java.
</p>

[Architecture](#-system-architecture) • [Class Diagram](#-class-diagram) • [Banking Operations](#-banking-operations) • [Getting Started](#-getting-started) • [Author](#-author)

</div>

---

## 📌 Overview

**Bank Management System** provides an automated banking terminal modeling customer account balances, transactional debit/credit safeguards, and interest accrual rates. Designed with clean Object-Oriented principles, it demonstrates robust domain modeling using Java and Apache Maven.

---

## 🏗️ System Architecture

```mermaid
classDiagram
    class Person {
        -int identifiant
        -String nomComplet
        +getNomComplet() String
        +getIdentifiant() int
    }

    class Client {
        -int nbClient
        +getNbClient() int
    }

    class Account {
        -String nbAccount
        -double solde
        -Client client
        +getSolde() double
        +setSolde(double solde)
        +getTypeCompte() String
    }

    class SavingsAccount {
        -double tauxInteret
        +getTypeCompte() String
    }

    class Bank {
        -String nomDeBank
        -String adress
        -List~Client~ client
        -List~Account~ account
        +AfficherLesComptes()
        +AjouterClient(Client c)
        +CreationDeCompteBancaire(Account compte)
        +consulterSolde(String numeroCompte)
        +Deposer(String accNum, double montant)
        +Retrait(String accNum, double montant)
    }

    Person <|-- Client : Extends
    Account <|-- SavingsAccount : Specializes
    Bank o-- Client : Aggregates
    Bank o-- Account : Aggregates
    Account --> Client : Holds
```

---

## ⚙️ Banking Operations

```mermaid
flowchart TD
    CLI["Bank Console Dispatcher"]

    subgraph Operations ["Ledger Capabilities"]
        Op1["1. Display All Bank Accounts"]
        Op2["2. Onboard New Customer"]
        Op3["3. Create Checking Account (Compte Courant)"]
        Op4["4. Inquire Live Balance"]
        Op5["5. Credit Deposit (Dépôt)"]
        Op6["6. Debit Withdrawal (Retrait avec Overdraft Protection)"]
        Op7["7. Create Yield Savings Account (Compte Épargne)"]
    end

    CLI --> Operations
```

---

## 🚀 Getting Started

### Prerequisites
* **Java Development Kit (JDK) 17+**
* **Apache Maven 3.8+**

### Installation & Run

1. **Clone the repository:**
   ```bash
   git clone https://github.com/Rida1019-taki/Bank_Management_System.git
   cd Bank_Management_System
   ```

2. **Build with Maven:**
   ```bash
   mvn clean compile
   ```

3. **Run the Bank Terminal:**
   ```bash
   mvn exec:java -Dexec.mainClass="org.example.Main"
   ```

---

## 👨‍💻 Author

**Rida Taki**  
*Full Stack & Mobile Developer | Java, Spring Boot, React, Flutter*

- 🌐 **Portfolio:** [www.ridataki.dev](https://www.ridataki.dev/)
- 💼 **LinkedIn:** [linkedin.com/in/rida-taki-bb44a8350](https://www.linkedin.com/in/rida-taki-bb44a8350)
- 🐙 **GitHub:** [@Rida1019-taki](https://github.com/Rida1019-taki)
- ✉️ **Email:** [takirida72@gmail.com](mailto:takirida72@gmail.com)

---

<div align="center">
  <sub>Built with ❤️ by Rida Taki. If you found this repository useful, consider giving it a ⭐!</sub>
</div>
