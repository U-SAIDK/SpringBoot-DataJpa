package com.example.springbootdatajpa.repository;


import com.example.springbootdatajpa.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;


///     ==  Repository Layer ==
// Purpose: Handles Database Operations.
// Spring JDBC:
//    @Repository
//    public class ProductRepository {
//
//        JdbcTemplate
//
//        SELECT ...
//        INSERT ...
//        UPDATE ...
//        DELETE ...
//
//    }

// Spring Data JPA:
//  We do NOT write:- JdbcTemplate, SQL Queries, RowMapper, ResultSet
// Instead we extend JpaRepository.
// Spring Data JPA automatically provides:save(),findAll(), findById(),deleteById(), count(), existsById()

@Repository
// Syntax:- public interface JpaRepository<T, ID> ->
// T: The type of the entity (e.g., User, Product) ; ID: The type of the primary key (e.g., Long, Integer)
public interface ProductRepository extends JpaRepository<Product,Integer> {

//    Product:-
//    -------
//    Entity Class
//
//    Integer
//    -------
//    Primary Key Data Type

//    Spring Data JPA automatically provides Methods:
//    save(), findAll(), findById(), deleteById(), count(), existsById()

/// DERIVED QUERY METHODS:- Spring Data JPA reads method names and automatically generates SQL.
/// Spring reads the Java field name, not the database column name.
// Ex 1:- Find Product By Product Name
//  Method Name:findBy + FieldName
    Product findByName(String prodName);

// Ex 2:- Find Product by Price
    List<Product> findByPrice(String price);

/// JPQL Query:- Custom Sql Query
// Uses Entity Name Not Table Name
//    @Query("SELECT p FROM Product p WHERE p.prodName = ?1")
//    Product getProductByName(String prodName);






}



