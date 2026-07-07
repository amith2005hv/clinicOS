# ClinicOS — Premium Clinic Management Dashboard

A robust, enterprise-grade Clinic Management System architecture optimized for premium medical clinic workflows. The application features secure multi-role access controls and full relational database data integrity.

Tech Stack

- **Backend:** Java, Spring Boot, Spring Data JPA, REST APIs
- **Database:** MySQL (Relational Schema Design)
- **Core Engineering:** Object-Oriented Programming (OOP), Data Structures & Algorithms
- **Frontend:** HTML5, CSS3, Asynchronous Vanilla JavaScript (Fetch API)

Security & Environment Setup

The application uses dynamic configuration variables to secure sensitive production credentials.

To run this project locally, you must configure your local database environment variable:

1. Open your IDE (e.g., IntelliJ IDEA).
2. Go to your Run/Debug Configurations for `ManagementApplication`.
3. Add the following to your **Environment Variables**:
   ```text
   DB_PASSWORD=your_local_mysql_password