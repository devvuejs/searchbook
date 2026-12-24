package com.myimdb.searchbook.model;

import org.springframework.stereotype.Component;

import java.util.concurrent.Flow;

@Component
public class Book {
    String title;
    String author;
    Integer id;
    Double price;

    public Book() {

    }

    public Book(String title, String author, Integer id, Double price) {
        this.title = title;
        this.author = author;
        this.id = id;
        this.price = price;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }
}
