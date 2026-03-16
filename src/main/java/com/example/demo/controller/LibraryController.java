package com.example.demo.controller;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.demo.model.Book;


@RestController
public class LibraryController {

    List<Book> bookList = new ArrayList<>();

    // 1 Welcome message
    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome to the Online Library System";
    }

    // 2 Count of books
    @GetMapping("/count")
    public int countBooks() {
        return 100;
    }

    // 3 Sample book price
    @GetMapping("/price")
    public double bookPrice() {
        return 499.99;
    }

    // 4 List of book titles
    @GetMapping("/books")
    public List<String> getBooks() {
        return Arrays.asList("Java Programming", "Spring Boot Guide", "Hibernate Basics");
    }

    // 5 Book using ID
    @GetMapping("/books/{id}")
    public String getBookById(@PathVariable int id) {
        return "Details of Book with ID: " + id;
    }

    // 6 Search book
    @GetMapping("/search")
    public String searchBook(@RequestParam String title) {
        return "Searching for book titled: " + title;
    }

    // 7 Author
    @GetMapping("/author/{name}")
    public String authorName(@PathVariable String name) {
        return "Books written by Author: " + name;
    }

    // 8 Add book
    @PostMapping("/addbook")
    public String addBook(@RequestBody Book book) {
        bookList.add(book);
        return "Book Added Successfully";
    }

    // 9 View books
    @GetMapping("/viewbooks")
    public List<Book> viewBooks() {
        return bookList;
    }
}