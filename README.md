# Data Base Project

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![JDBC](https://img.shields.io/badge/JDBC-Database_Connectivity-007396?style=for-the-badge&logo=java&logoColor=white)
![Architecture](https://img.shields.io/badge/Architecture-Relational_CRUD-blue?style=for-the-badge)

This repository contains a comprehensive Java desktop application integrated with a local SQL database. The system is designed to manage complex data related to interstellar migration, focusing on the evaluation of celestial environments, user settlements, and transport logistics.

## Project Overview

The application provides a centralized platform for managing the relocation of species from Earth to other habitable planets and satellites. It handles large-scale data processing to determine environmental suitability, manages user accounts, and facilitates the commercial aspect of purchasing residential space and booking transport services.

## Technical Implementation

* **Backend Architecture**: Developed using Java with the JDBC library for database connectivity.
* **Database Management**: Integrated with a local SQL server. All database interactions are executed through raw SQL queries, utilizing PreparedStatements to ensure data integrity and security.
* **Graphical User Interface**: A fully functional GUI allows users to interact with the database, providing forms for data entry, filtering, and transaction management.

## Key Functionalities

### Habitability Assessment Logic
The system includes a sophisticated engine for filtering celestial bodies based on specific environmental and physical parameters. This includes:
* Analysis of orbital distance and rotation speed.
* Evaluation of thermodynamic conditions and temperature stability.
* Monitoring of atmospheric composition and gas concentration levels.
* Assessment of gravitational fields and historical safety records.

### Settlement and Logistics Management
* **User Authentication**: A secure system for account creation and session management.
* **Real Estate Management**: Tools for browsing available residential units on various planets and managing the purchase of living space.
* **Transport Coordination**: A scheduling system for organizing departures from Earth, including time-sensitive booking and vessel assignment.
* **Transaction Tracking**: A dashboard for users to review their complete history of property acquisitions and travel arrangements.

### Data Model
The relational database is structured to support high-performance operations across several domains:
* **Celestial Records**: Detailed information on explored planets, satellites, and historical mission results.
* **Infrastructure**: Tracking of residential buildings and available units.
* **User Data and Commerce**: Management of citizen profiles, relocation lists, and financial records for purchases.
