# My Shangri-La Referendum  System
Chisom Izundu - ci50
 CO3102/CO7102


This is a Spring Boot web application for managing the Shangri-La referendum. It allows citizens over 18 to register using a valid SCC code (typed or scanned qr code), vote on active referendums, and allows the Election Commission to manage polls through editing existing ones, opening or closing votings or creating new ones.

Prerequisites
Java Development Kit (JDK) 17 or higher
MySQL Database
Maven

## How to Run the Application


1.  **Database Setup:**
    * Open your MySQL client (Workbench or Command Line).
    * Create a database schema (e.g., `referendum`).
    * Run the file included in this submission to set up tables and default data.
    * Update `src/main/resources/application.properties` with your MySQL username and password.

2.  **Build and Run:**
    * Open the project in IntelliJ IDEA or Eclipse.
    * Run the main class
    * The application will start at `http://localhost:8080`.

## Access Credentials- to access the election commission there is one email and password

* **Election Commission (Admin):**
    * Email: ec@referendum.gov.sr
    * Password: Shangrilavote&2025@




* **Voter:**
    * You can register a new voter using any unused SCC code from the database.

## REST API (Task 2)
The application includes a RESTful API for automated testing:
* **Get All Open Referendums:** `GET http://localhost:8080/mslr/referendums?status=open`
* **Get Referendum by ID:** `GET http://localhost:8080/mslr/referendum/1`

## Technologies Used
* Java Spring Boot (Backend)
* Thymeleaf (Frontend)
* MySQL (Database)
* Bootstrap 5 (Styling)