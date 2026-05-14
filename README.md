# 📚 University Library Management System

A portable, modular desktop application written in **Java 17** implementing the **Model-View-Controller (MVC)** architectural pattern. This system features an automated data persistence layer utilizing **JDBC** and an embedded **SQLite** engine, designed as a core portfolio project for admissions to the **L3 MIAGE / Polytech Paris-Saclay** programs.

---

## 🛠️ Architecture & Design Patterns

The application strictly adheres to the **Separation of Concerns (SoC)** principle to ensure high maintainability, clean testability, and decoupled modules.

[ User Interface / Terminal ]
│  ▲
(Reads)│  │(Updates)
▼  │
[ Controller ]
│  ▲
(Invokes CRUD) │  │ (Returns ResultSets)
▼  │
[ Model ]  ◄──(JDBC Connection)──► [ SQLite Database ]

* **Model (`DatabaseHandler.java`):** Manages low-level database lifecycles, connection pooling via driver management, and raw transactional states.
* **Controller (`Main.java`):** Orchestrates business logic, parses data, executes SQL Statements, handles `ResultSet` data streams, and handles comprehensive runtime exception tracking (`SQLException`).
* **View (Terminal Output):** Delivers a clean, real-time command-line interface tracking connection states and database mutations.

---

## 🚀 Key Features

* **Automated Schema Generation (DDL):** Programmatically verifies database structures at runtime, executing defensive `CREATE TABLE IF NOT EXISTS` clauses to eliminate manual SQL setup scripts.
* **Persistent Data Lifecycle (DML):** Implements robust database entries (`INSERT INTO`) and custom record fetching (`SELECT *`), ensuring data lives on across application lifecycles.
* **Zero-Configuration Portability:** Leverages an embedded relational database layout, meaning reviewers can clone and run the system locally with zero external database configuration needed.
* **Build Lifecycle Automation:** Managed completely via **Maven** for clean dependency trees, plugin isolation, and predictable builds.

---

## 💻 Tech Stack & Tooling

* **Language Environment:** Java 17 (Temurin OpenJDK)
* **Persistence Technology:** JDBC (Java Database Connectivity) API
* **Database Engine:** SQLite JDBC Driver (`org.xerial:sqlite-jdbc`)
* **Logging Middleware:** SLF4J Abstraction Layer
* **Project Lifecycle Management:** Maven 3

---

## ⚡ Engineering Adaptability & Resilience

During the initial architectural phases, the project targeted a native high-concurrency **MySQL** ecosystem. However, local deployment constraints on legacy compilation toolchains (specifically macOS 12 environment bottlenecks encountering modern linker flag exceptions with `-no_warn_duplicate_libraries`) threatened project timelines.

Demonstrating strong engineering agility, **the persistence layer was decoupled and successfully abstracted to a portable, lightweight SQLite engine via JDBC.** This technical pivot preserved 100% of the relational data structure, retained rigorous exception handling patterns, and heavily maximized the final application's portability for university admissions evaluators.

---

## 🏃‍♂️ How to Run the Application

### Prerequisites
* Java Development Kit (JDK) 17 or higher
* IntelliJ IDEA (Community or Ultimate Edition)

### Setup Steps
1.  **Clone the Repository:**
    ```bash
    git clone [https://github.com/Imran-oued/LibrarySystem-Java-MVC.git](https://github.com/Imran-oued/LibrarySystem-Java-MVC.git)
    ```
2.  **Open in IntelliJ:**
    Open IntelliJ IDEA, select *Open*, and choose the cloned `LibrarySystem-Java-MVC` root folder.
3.  **Sync Dependencies:**
    Allow IntelliJ to automatically detect the `pom.xml` file and resolve all Maven dependencies.
4.  **Execute:**
    Navigate to `src/main/java/org/example/Main.java`, right-click, and select **Run 'Main.main()'**.

---
*Developed by Imran Ouedraogo as a demonstration of backend software architecture and algorithmic rigor.*
