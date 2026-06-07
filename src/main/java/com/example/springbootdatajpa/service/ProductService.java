package com.example.springbootdatajpa.service;

import com.example.springbootdatajpa.model.Product;
import com.example.springbootdatajpa.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/// == SERVICE LAYER ==
// Purpose: Contains Business Logic.
// Controller should NEVER directly talk to Database.
// Flow: Controller -> Servicr -> Repository -> Database

@Service
public class ProductService {

/// ==    DEPENDENCY (Field)INJECTION ==
//    Spring automatically creates ProductRepository object and injects it here.


    @Autowired
    private ProductRepository repo;

    /*
    =========================================================================
    GET ALL PRODUCTS
    =========================================================================

    Spring JDBC:
    ------------

    String sql =
        "select * from product";

    jdbcTemplate.query(...);

    Spring Data JPA:
    ----------------

    repo.findAll();

    Hibernate generates:

    SELECT * FROM product

    =========================================================================
    */

    public List<Product> getProducts() {
        return repo.findAll();
    }

    /*
    =========================================================================
    GET PRODUCT BY ID
    =========================================================================

    Spring JDBC:
    ------------

    SELECT * FROM product
    WHERE prod_id = ?

    Spring Data JPA:
    ----------------

    repo.findById(id)

    =========================================================================
    */

    public Product getProductById(int prodId) {
        return repo.findById(prodId).orElse(null);
    }

    /*
    =========================================================================
    ADD PRODUCT
    =========================================================================

    Spring JDBC:
    ------------

    INSERT INTO product ...

    Spring Data JPA:
    ----------------

    repo.save(product)

    =========================================================================
    */

    public void addProduct(Product product) {
        repo.save(product);
    }

    /*
    =========================================================================
    UPDATE PRODUCT
    =========================================================================

    Spring JDBC:
    ------------

    UPDATE product ...

    Spring Data JPA:
    ----------------

    repo.save(product)

    save() handles both:

    INSERT
    UPDATE

    depending on whether the ID exists.

    =========================================================================
    */

    public void updateProduct(Product product) {
        repo.save(product);
    }

    /*
    =========================================================================
    DELETE PRODUCT
    =========================================================================

    Spring JDBC:
    ------------

    DELETE FROM product
    WHERE prod_id = ?

    Spring Data JPA:
    ----------------

    repo.deleteById(id)

    =========================================================================
    */

    public void deleteProduct(int prodId) {
        repo.deleteById(prodId);
    }
}