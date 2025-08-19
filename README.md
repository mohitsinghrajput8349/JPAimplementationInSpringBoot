Spring Boot (REST API)

Spring Data JPA (ORM)

MySQL Database Integration

CRUD Operations on Student

Hibernate auto DDL (update)


project structure 
src/main/java/com/example/demo
 ┣ 📂 model or entity
 ┃ ┗ Student.java
 ┣ 📂 repository
 ┃ ┗ StudentRepository.java
 ┣ 📂 controller
 ┃ ┗ StudentController.java
 ┗ Application.java
 
Spring Boot simplifies Java application development by auto-configuring dependencies.
JPA (Java Persistence API) is a specification that defines how Java objects map to database tables (ORM – Object Relational Mapping).
Spring Data JPA is an implementation that builds on top of JPA and Hibernate, reducing boilerplate code.


Database Connectivity (MySQL)
Spring Boot connects to MySQL using JDBC driver (mysql-connector-java).

Entity Class
An Entity represents a table in the database. {@Entity}

Repository Layer
Instead of writing complex DAO code, Spring Data JPA provides JpaRepository interface.
It includes CRUD methods like save(), findAll(), deleteById() etc.

service 
contain business logic  ....not particualarly used in project we have written this in controller only

Controller Layer
Exposes REST endpoints (/students) to the outside world.
Accepts requests, delegates work to the service layer, and returns responses (usually JSON).
Example: GET /students → returns list of all students.





