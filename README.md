# BookPartner - Detailed Project Documentation

## 1. Introduction & Overview

**BookPartner** is a comprehensive, full-stack Spring Boot application designed to manage the entire lifecycle of book publishing and dealership operations. The system is built to act as a centralized management tool for authors, publishers, book titles, retail stores, sales transactions, and internal employee structures.

The application leverages a robust relational database schema originally inspired by classic database management systems (like the Microsoft SQL Server "pubs" database). It provides a full server-side rendered (SSR) web interface using Thymeleaf, allowing users to interact with every entity through intuitive CRUD (Create, Read, Update, Delete) forms.

---

## 2. System Architecture

The application is built using a classic, monolithic **N-Tier Architecture**, strictly adhering to the **Model-View-Controller (MVC)** design pattern. 

### 2.1 The Layers

- **Domain/Entity Layer** (`com.example.bookpartner.model.*`): 
  - Contains POJOs (Plain Old Java Objects) annotated with JPA (Java Persistence API) annotations (`@Entity`, `@Table`, `@Id`, `@Column`, `@ManyToOne`, etc.). These classes directly map to the rows and columns in the MySQL database.
- **Data Access Layer** (`com.example.bookpartner.repository.*`):
  - Interface definitions that extend Spring Data JPA's `JpaRepository`. This layer handles all database interactions (saving, finding, deleting) without requiring custom SQL queries, abstracting the JDBC complexity.
- **Web/Controller Layer** (`com.example.bookpartner.controller.*`):
  - Java classes annotated with `@Controller`. This layer processes incoming HTTP requests (GET, POST), interacts with the Repositories to fetch or modify data, sets data in the Spring `Model`, and resolves the view name to be rendered by Thymeleaf.
- **Presentation/View Layer** (`src/main/resources/templates/*`):
  - HTML templates integrated with the Thymeleaf templating engine (`th:text`, `th:each`, `th:field`). These pages dynamically render the data provided by the Controllers.

### 2.2 Entity Relationships (ER)

The application manages several complex relationships:
- **One-to-Many / Many-to-One:**
  - A `Publisher` has many `Title`s. (A title belongs to one publisher).
  - A `Publisher` has many `Employee`s.
  - A `Store` has many `Sale`s.
  - A `Title` has many `Sale`s, `Discount`s, and `RoySched` (Royalty Schedules).
  - A `Job` is assigned to many `Employee`s.
- **Many-to-Many:**
  - `Author` and `Title` share a many-to-many relationship, resolved by the associative `TitleAuthor` composite entity.

---

## 3. Technology Stack & Versions

| Component | Technology | Version / Details | Purpose |
| :--- | :--- | :--- | :--- |
| **Language** | Java | 17 LTS | Core programming language of the application. |
| **Framework** | Spring Boot | 3.2.2 | The foundational application framework. |
| **Web MVC** | Spring Web | - | Handles REST/HTTP configurations and controllers. |
| **ORM / Data** | Spring Data JPA & Hibernate | 6.4.1.Final | Maps Java Objects to relational database tables. |
| **View Engine**| Thymeleaf | - | Renders server-side HTML dynamically. |
| **Database** | MySQL | 8.x | The primary relational database management system. |
| **Validation** | Spring validation & Hibernate Validator | - | Validates incoming web request payloads (`@Valid`, constraints). |
| **Boilerplate**| Lombok | - | Auto-generates getters, setters, and constructors to keep code clean. |
| **Build Tool** | Maven Wrapper (`./mvnw`) | - | Manages compilation, dependencies, and execution. |

---

## 4. Prerequisites

To successfully deploy, build, and run the BookPartner application on a local machine, you must have the following installed:

1. **Java Development Kit (JDK) 17**: Ensure `JAVA_HOME` is set.
2. **MySQL Server (Community Edition)**: Operating on localhost at the default port `3306`.
3. **Maven** (Optional): A local Maven installation is not strictly required since the project includes a Maven wrapper environment (`mvnw`/`mvnw.cmd`).

---

## 5. Detailed Installation & Setup Guide

### 5.1 Database Setup

The application is programmed to run against a database schema named **`pubs`**. You must configure your local MySQL instance to allow the application access.

1. Turn on your local MySQL service.
2. Obtain your root credentials (e.g., username `root`, password `yourpassword`).
3. *(Optional)* Start a MySQL shell if you wish to manually inspect records:
   ```bash
   mysql -u root -p
   ```

### 5.2 Application Configuration (`application.properties`)

Navigate to `src/main/resources/application.properties`. Ensure the following properties reflect your system's MySQL credentials:

```properties
# MySQL Connection Configuration
# NOTE: createDatabaseIfNotExist=true creates the literal 'pubs' schema automatically
spring.datasource.url=jdbc:mysql://localhost:3306/pubs?useSSL=false&serverTimezone=UTC&createDatabaseIfNotExist=true

# Replace 'yourpassword' with your actual root MySQL password
spring.datasource.username=root
spring.datasource.password=yourpassword

spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

# JPA & Hibernate Configurations
# We use 'none' because our explicit schema.sql generates the DDL architecture.
spring.jpa.hibernate.ddl-auto=none
spring.jpa.show-sql=true

# Server configuration
# To avoid conflicts with continuous integration tools (like Jenkins on 8080), 
# this application runs on 8081.
server.port=8081

# Disable Thymeleaf cache to ensure immediate HTML refresh during development
spring.thymeleaf.cache=false
```

### 5.3 Initializing Scripts (`schema.sql` & `data.sql`)

Spring Boot automatically detects `schema.sql` and `data.sql` inside the `src/main/resources/` directory. 
- **`schema.sql`**: Drops all existing tables in `pubs` and reconstructs them cleanly mapping to the defined entities. It establishes hard constraints, limits, regular expressions for formatting, and primary/foreign keys.
- **`data.sql`**: Injects test records (Seed data) making testing the UI straightforward right from the launch.

### 5.4 Running the Application

1. Open your terminal and navigate to the project directory:
   ```bash
   cd /path/to/BookPartner/Book_partner_demo
   ```
2. Compile and launch the embedded Tomcat server via Maven Wrapper:
   - On **Linux / macOS**:
     ```bash
     ./mvnw spring-boot:run
     ```
   - On **Windows**:
     ```cmd
     mvnw.cmd spring-boot:run
     ```
3. Look for the console message indicating success:
   ```log
   Started BookPartnerApplication in X.XXX seconds
   Tomcat started on port 8081 (http) with context path ''
   ```
4. Access the web user interface in your browser: [http://localhost:8081](http://localhost:8081)

---

## 6. Directory Structure

```text
Book_partner_demo
├── src
│   ├── main
│   │   ├── java
│   │   │   └── com
│   │   │       └── example
│   │   │           └── bookpartner
│   │   │               ├── BookPartnerApplication.java  (App Entry point)
│   │   │               ├── controller/                  (Web Layer: XController.java)
│   │   │               ├── model/                       (Domain Layer: X.java)
│   │   │               └── repository/                  (Data Layer: XRepository.java)
│   │   └── resources
│   │       ├── application.properties    (Environment Config)
│   │       ├── data.sql                  (Initial Dummy Data Records)
│   │       ├── schema.sql                (Database Schema Creation)
│   │       └── templates/                (Thymeleaf HTML Views)
│   │           ├── authors/              (list.html, form.html, detail.html)
│   │           ├── publishers/
│   │           ├── titles/
│   │           ├── employees/
│   │           └── ... (other entities)
├── mvnw                                  (Maven Unix Wrapper Script)
├── mvnw.cmd                              (Maven Windows Wrapper Script)
├── pom.xml                               (Maven Dependencies and Project Configuration)
└── README.md                             (Detailed Project Documentation)
```

---

## 7. Database Entity Schema Detail

An overview of every table instantiated by `schema.sql` and managed by the JPA Models:

| Table / Entity | ID type | Description / Usage | Important Relationships |
| :--- | :--- | :--- | :--- |
| **authors** | `CHAR(11)` | Literary authors associated with book titles. | - |
| **publishers** | `CHAR(4)` | Companies that publish the titles and employ workers. | 1 Publisher manages N Titles/Employees. |
| **titles** | `VARCHAR(10)` | Individual book commodities and volumes. | Belongs to Publisher. Relates to Authors. |
| **titleauthor** | Composite | Intersection table bridging Many Titles and Many Authors. | Maps `au_id` directly to `title_id`. |
| **stores** | `CHAR(4)` | Retail bookstore outlets. | 1 Store handles N Sales. |
| **sales** | Composite | Logged transactional purchases of a specified `Title` by a `Store`. | Belongs to Store and Title. |
| **roysched** | `INT` | Royalty schedule configurations dictating author compensations. | Belongs to Title. |
| **discounts** | `VARCHAR(40)` | Store-specific discounting parameters. | Belongs optionally to a Store. |
| **jobs** | `SMALLINT` | Defined internal corporate positions and tier levels. | 1 Job is assigned to N Employees. |
| **employee** | `VARCHAR(10)` | Individual staff members working for a specific publisher. | Belongs to Publisher and Job. |

---

## 8. Web Flow & View Endpoints

Every major entity has been equipped with an identical, functional interface designed to list, create, edit, and examine detailed records.

### Path Variable Conventions
Substitute `{entity}` with standard nouns (`authors`, `publishers`, `titles`, `stores`, `sales`, `jobs`, `employees`, `discounts`, `roysched`).

| HTTP Method | URL Path | Controller Behavior | Thymeleaf View Path |
| :--- | :--- | :--- | :--- |
| **GET** | `/{entity}` | Fetches all records from Repository. Returns a table list view. | `templates/{entity}/list.html` |
| **GET** | `/{entity}/{id}` | Fetches detailed data for a specific single record ID. | `templates/{entity}/detail.html` |
| **GET** | `/{entity}/new` | Loads an empty data form to generate a new record. | `templates/{entity}/form.html` |
| **POST** | `/{entity}` | Submitted action from `/new`. Validates and Saves to Database. Redirects to `/`. | Redirects to `/{entity}` |
| **GET** | `/{entity}/{id}/edit` | Fetches specific record, pre-populating a form for mutation. | `templates/{entity}/form.html` |
| **POST** | `/{entity}/{id}` | Pushes updated form data to Database. Overwrites properties. | Redirects to `/{entity}` |
| **GET** | `/{entity}/{id}/delete`| Triggers removal function. Wipes record permanently. | Redirects to `/{entity}` |

**Note**: Composite Keys (`titleauthor` and `sales`) typically take multiple identifiers in standard implementations. For this specific UI, they accept delimited ID structures or leverage specific routing techniques to pinpoint the primary keys bridging the objects.

---

## 9. Conclusion

BookPartner acts as a robust template reflecting scalable standard enterprise Java practices. It guarantees data integrity through explicit check constraints (enforced by MySQL), encapsulates logic functionally inside repositories, establishes resilient object-relational mapping arrays, and reliably generates robust Server-Side UI interfaces through standard Spring HTTP dispatchers.
