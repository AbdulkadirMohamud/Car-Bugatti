# 🏎️ Bugatti Maintenance & Alarm Service (Enterprise Spring Boot API)

Een gelaagde REST API gebouwd met **Java 21** en **Spring Boot 3**, ontworpen volgens enterprise-architectuurprincipes voor het beheren van voertuigen en geplande onderhoudsalarmen.

## 🏗️ Architectuur & Ontwerpkeuzes
Dit project is opgebouwd volgens *Separation of Concerns*:
* **`controller`**: REST endpoints met Bean Validation (`@Valid`) voor veilige invoercontrole.
* **`service`**: Bedrijfslogica en transactioneel beheer (`@Transactional`).
* **`repository`**: Data-toegang via Spring Data JPA.
* **`entity`**: Databasemodellen met relational mapping (`@ManyToOne`) en Optimistic Locking (`@Version`).
* **`dto`**: Java `records` om interne database-entiteiten af te schermen van de buitenwereld.
* **`exception`**: Gestandaardiseerde domein-exceptions (`ResourceNotFoundException`).

## 🛠️ Gebruikte Technologieën
* **Java 21** & **Spring Boot 3.4**
* **Spring Data JPA** & **H2 In-Memory Database**
* **Jakarta Bean Validation**
* **JUnit 5** & **Mockito** (Unit Testing)
* **Maven**

## 🚀 Applicatie Starten
1. Clone deze repository:
   ```bash
   git clone https://github.com
   ```
2. Start de applicatie via Maven of IntelliJ (`BugattiApplication.java`):
   ```bash
   mvn spring-boot:run
   ```
3. Open de H2 Database Console in je browser:
    * URL: `http://localhost:8080/h2-console`
    * JDBC URL: `jdbc:h2:mem:bugattidb`
    * Gebruikersnaam: `sa` (wachtwoord leeg laten)

## 📡 API Endpoints

| Methode | Endpoint | Beschrijving |
| :--- | :--- | :--- |
| `POST` | `/api/v1/cars/{carId}/alarms` | Plan een nieuw onderhoudsalarm voor een auto |
| `GET` | `/api/v1/cars/{carId}/alarms` | Haal alle geplande alarmen op voor een auto |

## 🧪 Tests Draaien
Voer de geautomatiseerde JUnit 5 & Mockito unit tests uit met:
```bash
mvn test
```
