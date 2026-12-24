package com.myimdb.searchbook.controller;

import com.myimdb.searchbook.model.Book;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

@RestController
public class BookController {

    Map<Integer, Book> books = new HashMap<>();

    public BookController() {
        books.put(1, new Book("Day Night1","Dev",1, 551.55));
        books.put(2, new Book("Day Night2","Dev2",2, 552.55));
        books.put(3, new Book("Day Night3","Dev3",3, 553.55));
    }

    @GetMapping("/hello")
    public String getHello() {
        return "Hello World!";
    }

    @GetMapping("/Bye")
    public String getBye() {
        return "Bye World!";
    }

    @GetMapping("/getAllBooks")
    public Collection<Book> getAllBooks() {
        return books.values();
    }

    @GetMapping("/getBookById/{id}")
    public Book getBookById(@PathVariable Integer id) {
        return books.get(id);
    }

    @PostMapping("/addBook")
    public Book addBook(@RequestBody Book book) {
        books.put(book.getId(), book);
        return book;
    }

    @DeleteMapping("/deleteBookById/{id}")
    public String deleteBookById(@PathVariable Integer id) {
        books.remove(id);
        return "Book has been deleted";
    }
}
