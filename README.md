# Hospital Management System

A Spring Boot application with a MySQL database.

## Requirements

- Java 17 or later
- MySQL

Create a MySQL database named `hospital-db`, then set the `DB_PASSWORD` environment variable to the password for your local MySQL account.

In PowerShell:

```powershell
$env:DB_PASSWORD = "your-database-password"
.\mvnw.cmd spring-boot:run
```
