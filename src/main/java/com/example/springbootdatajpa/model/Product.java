package com.example.springbootdatajpa.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

///   == ENTITY CLASS / Model ==
//    What is an Entity?
//    An Entity is a Java Class that is mapped to a Database Table.
//    Without JPA:Product is just a Java Object.
//    With JPA: Product becomes a Database Entity.
//
//    Hibernate will automatically map:
//     Java Object
//          ↕
//     Database


@Entity
@Table(name = "products")
public class Product {

// @Id Annotaion -> These makes the column values unique (Primary key)
// It is Manditory to have atleast one @Id(Primary key)
    @Id
// @GeneratedValue(strategy = GenerationType.IDENTITY) ->
// These is a Optional Annotation whos work is to increment values like 1,2,3,4.....
    private int prodId;

// @Column lets you decide the column if not provided it will use default variable name
    @Column(name = "prodName")
    private String prodName;

    @Column(name = "price")
    private String price;

    public Product() {
    }

    public Product(int prodId, String prodName, String price) {
        this.prodId = prodId;
        this.prodName = prodName;
        this.price = price;
    }

    public int getProdId() {
        return prodId;
    }

    public void setProdId(int prodId) {
        this.prodId = prodId;
    }

    public String getProdName() {
        return prodName;
    }

    public void setProdName(String prodName) {
        this.prodName = prodName;
    }

    public String getPrice() {
        return price;
    }

    public void setPrice(String price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "Product{" +
                "prodId=" + prodId +
                ", prodName='" + prodName + '\'' +
                ", price='" + price + '\'' +
                '}';
    }
}