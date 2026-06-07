/// JPA :- Java Persistence Api (Persistence -> Permanently save)
///  JPA (Java Persistence API) is a Java specification that provides a standard way to manage, store, retrieve,
///   and manipulate data between Java objects and relational databases.

///   Spring Data JPA is a Spring Framework module built on top of JPA that simplifies database access by providing
///  repository interfaces, automatic query generation, and seamless integration with JPA providers like Hibernate.

// Your Code -> -> SpringDataJpa ->Hibernate -> JDBC -> DB(PostgreSQL)
// Spring Data JPA -> Provides Repository methods
// Hibernate -> Generates SQL
// JDBC -> Executes SQL
// Database -> Store Data


package com.example.springbootdatajpa;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringBootDataJpaApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringBootDataJpaApplication.class, args);
    }

    }
