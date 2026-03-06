# Orders Management Systems - TP_Assignment3

A Java-based warehouse management application designed to handle client orders, product stock, and billing through a sophisticated technical architecture.

## Overview
This project was developed as part of the **Programming Techniques** course at the Technical University of Cluj-Napoca. It simulates a real-world warehouse scenario where users can manage clients, products, and process complex orders.

## Key Technical Features
To meet advanced programming requirements, the application implements:

* **Layered Architecture:** Organized into four distinct layers: `dataAccessLayer`, `businessLayer`, `model`, and `presentation` to ensure separation of concerns.
* **Dynamic Reflection API:** * **Generic DAO:** Used reflection to create a generic class for database access (CRUD), dynamically generating SQL queries based on object properties.
    * **Automated UI Tables:** Integrated a reflection-based method to automatically generate table headers and populate data in the GUI (JTable) for any object type.
* **Modern Java Features:**
    * **Java Records:** Used to implement an immutable `Bill` class for logging transactions.
    * **Lambdas & Streams:** Employed for efficient processing of lists and arrays.
* **Relational Database:** Integrated with a MySQL/PostgreSQL database to manage `Client`, `Product`, and `Order` tables with referential integrity.

## System Logic
* **Order Processing:** Validates stock levels before finalizing orders. If stock is insufficient, an "under-stock" message is displayed.
* **Automated Billing:** For every successful order, a `Bill` object is generated and stored in a persistent `Log` table.

## Technical Stack
* **Language:** Java
* **Database:** PostgreSQL 
* **Architecture:** Layered Pattern 
* **Tools:** Java Reflection, JDBC, Lambdas
