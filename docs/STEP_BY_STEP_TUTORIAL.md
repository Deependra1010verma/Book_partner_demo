# BookPartner Application - Comprehensive Step-by-Step Beginner Tutorial

If you want to build this project completely yourself from scratch, this document is your ultimate guide. It explains **where we started**, **how we built it step-by-step with real code examples**, **what problems we faced**, and features a massive **Evaluator Q&A section** to help you pass any project viva/evaluation.

---

## Phase 1: Preparation & Setup

### 1. What do you need?
- **Java 17** (or newer)
- **MySQL Server** (Running locally on port 3306)
- **An IDE** (IntelliJ IDEA, Eclipse, or VS Code)

### 2. Create the Project (Spring Initializr)
Go to [start.spring.io](https://start.spring.io/) and generate a project with these settings:
- **Project:** Maven
- **Language:** Java
- **Spring Boot:** 3.2.2
- **Dependencies:** `Spring Web`, `Spring Data JPA`, `MySQL Driver`, `Thymeleaf`, `Validation`, `Lombok`.

Download the `.zip`, extract it, and open it in your IDE.

---

## Phase 2: Connecting the Database

### 1. `application.properties`
Open `src/main/resources/application.properties` and add your database configuration.

```properties
# Tell it where MySQL is and what the database filename should be ('pubs')
# ?createDatabaseIfNotExist=true creates the database automatically if it's missing!
spring.datasource.url=jdbc:mysql://localhost:3306/pubs?useSSL=false&serverTimezone=UTC&createDatabaseIfNotExist=true

# Replace with your MySQL username and password
spring.datasource.username=root
spring.datasource.password=yourpassword
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

# Change the port from 8080 to 8081 to avoid Jenkins port conflicts
server.port=8081

# We explicitly turn off Hibernate auto-creating tables because we use schema.sql
spring.jpa.hibernate.ddl-auto=none
```

### 2. `schema.sql` and `data.sql`
In `src/main/resources/`, we create two files.
- **`schema.sql`**: Defines our tables structurally. 
```sql
CREATE TABLE authors (
  au_id CHAR(11) NOT NULL PRIMARY KEY,
  au_lname VARCHAR(40) NOT NULL,
  au_fname VARCHAR(20) NOT NULL
);
```
- **`data.sql`**: Inserts dummy testing data into the tables.
```sql
INSERT INTO authors (au_id, au_lname, au_fname) VALUES ('172-32-1176', 'White', 'Johnson');
```

---

## Phase 3: Writing the Application (MVC Architecture)

We strictly use the **MVC (Model-View-Controller)** pattern. You build upwards from Database to Browser: `Model -> Repository -> Controller -> View`.

### Step 1: Create the Models (Entities)
Inside `com.example.bookpartner.model`, we create Java classes that represent MySQL tables.

**Example: `Author.java`**
```java
package com.example.bookpartner.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Column;
import lombok.Data; // Automatically creates Getters/Setters

@Entity // Tells Spring this is a database table
@Table(name = "authors") // Matches the schema.sql table name
@Data
public class Author {
    @Id // Denotes the Primary Key
    @Column(name = "au_id", length = 11)
    private String id;

    @Column(name = "au_fname", length = 20)
    private String firstName;

    @Column(name = "au_lname", length = 40)
    private String lastName;
}
```

### Step 2: Create the Repositories
Inside `com.example.bookpartner.repository`, we create Interfaces to interact with the database.

**Example: `AuthorRepository.java`**
```java
package com.example.bookpartner.repository;

import com.example.bookpartner.model.Author;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AuthorRepository extends JpaRepository<Author, String> {
    // JpaRepository gives us findAll(), findById(), save(), deleteById() for free!
}
```

### Step 3: Create the Controllers
Controllers answer HTTP web requests and link Repositories to Thymeleaf HTML files.

**Example: `AuthorController.java`**
```java
package com.example.bookpartner.controller;

import com.example.bookpartner.model.Author;
import com.example.bookpartner.repository.AuthorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller // Marks it as a Web Controller
@RequiredArgsConstructor
public class AuthorController {

    private final AuthorRepository authorRepository;

    @GetMapping("/authors") // When user visits http://localhost:8081/authors
    public String listAuthors(Model model) {
        // Fetch all authors from database
        model.addAttribute("authors", authorRepository.findAll()); 
        // Return the HTML file: src/main/resources/templates/authors/list.html
        return "authors/list"; 
    }
}
```

### Step 4: Create the Views (Thymeleaf HTML)
Instead of normal HTML, we use Thymeleaf tags in `src/main/resources/templates/authors/list.html` to loop over the Java data.

```html
<!DOCTYPE html>
<html xmlns:th="http://www.thymeleaf.org">
<head><title>Authors List</title></head>
<body>
    <h1>Authors</h1>
    <table>
        <tr>
            <th>First Name</th>
            <th>Last Name</th>
        </tr>
        <!-- Loop through the 'authors' list sent by the Controller -->
        <tr th:each="author : ${authors}">
            <!-- Print out the specific Java variables -->
            <td th:text="${author.firstName}"></td>
            <td th:text="${author.lastName}"></td>
        </tr>
    </table>
</body>
</html>
```

---

## Phase 4: Problems Faced & Solutions (Troubleshooting)

1. **Port Already in Use Error (8080):**
   - *Problem:* Jenkins was using port 8080.
   - *Solution:* Added `server.port=8081` to `application.properties`.

2. **HibernateException: Unable to determine Dialect:**
   - *Problem:* Spring couldn't find the `pubs` database because it didn't exist in MySQL.
   - *Solution:* Added `createDatabaseIfNotExist=true` to the JDBC connection string so it generated automatically!

3. **500 Internal Server Error (Property not found):**
   - *Problem:* The HTML file said `${publisher.pubName}`, but our Java `Publisher.java` model named the variable `private String name;`.
   - *Solution:* Checked the exact Java variable mappings and changed the HTML to `${publisher.name}` globally.

---

## Phase 5: Evaluator Viva Q&A (How to answer questions)

Evaluators usually test checking if you actually know what the code is doing. Study these deeply.

### 1. Architecture & Spring Boot Basics

**Q: What is Spring Boot and why did you use it over normal Java Spring?**
> **Answer:** Spring Boot builds on top of the Spring framework to simplify setup. It uses "Convention over Configuration", meaning it assumes default values so I didn't have to write complex XML files. It also comes with an embedded Tomcat server, so I don't need to install external web servers to run the app.

**Q: Explain the MVC architecture in your project.**
> **Answer:** MVC stands for Model-View-Controller. 
> - **Model:** My Java classes annotated with `@Entity` that map directly to the MySQL database.
> - **View:** My Thymeleaf HTML templates that display data to the user.
> - **Controller:** My `@Controller` Java classes that take HTTP requests from the View, talk to the Repository, and send data back to the View via the `Model` object.

**Q: How does the application connect to the database without you writing JDBC connection code?**
> **Answer:** I used **Spring Data JPA**. By configuring `spring.datasource.url` in my `application.properties`, Spring Boot automatically creates a connection pool (`HikariCP`) at startup and manages the connections for me.

### 2. JPA & Database Relations

**Q: What is the difference between `@Entity` and `@Table`?**
> **Answer:** `@Entity` is a required JPA annotation indicating that the Java class represents a persistent database object. `@Table` is optional, but I specifically used it (`@Table(name="authors")`) because my Java class might be named `Author` but my SQL table is exactly named `authors`.

**Q: What does `JpaRepository<Author, String>` mean in your repository?**
> **Answer:** It's an interface extending Spring Data JPA. By passing `<Author, String>`, I am telling Spring "This repository handles the `Author` entity, and its Primary Key (`@Id`) is of type `String`". Spring instantly generates all the standard CRUD methods for me based on this signature.

**Q: In your `Employee` class, what does `@ManyToOne` mean?**
> **Answer:** It defines a foreign key database relationship. Many employees can belong to ONE Publisher. I used `@ManyToOne` above the `Publisher publisher;` variable so Hibernate knows how to auto-fetch the associated Publisher when it loads an Employee.

### 3. Thymeleaf & Front-end

**Q: Why use Thymeleaf instead of React or Angular?**
> **Answer:** Thymeleaf is a Server-Side Rendering (SSR) template engine natively supported by Spring. Since this is an administrative CRUD app, Thymeleaf allowed me to rapidly build the views using normal HTML attributes (`th:text`) combined with Spring MVC, without the heavy overhead of setting up a separate JavaScript SPA API backend.

**Q: What does `th:each` and `th:field` do in your HTML?**
> **Answer:** `th:each` is a Thymeleaf loop equivalent to a Java `for (Object o : list)` loop. It generates a new HTML table row for every item in the list. `th:field` auto-generates the `id`, `name`, and `value` attributes on an `<input>` tag to perfectly bind it to my Java Model during form submissions.

### 4. Project specifics & Troubleshooting

**Q: How do your table schemas (`schema.sql`) actually execute?**
> **Answer:** Spring Boot has a built-in feature where it automatically seeks out `schema.sql` and `data.sql` inside the `src/main/resources/` directory during startup and executes them against the database. 

**Q: How do you handle Form Validation?**
> **Answer:** I included `spring-boot-starter-validation`. I can place annotations like `@NotBlank` or `@Size` on my Entity variables, and then place `@Valid` inside my Controller method parameters. If the HTML form submits bad data, Spring catches it automatically before it hits the database and populates a `BindingResult` interface to send errors back.
