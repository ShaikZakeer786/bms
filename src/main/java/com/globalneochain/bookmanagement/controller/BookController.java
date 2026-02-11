package com.globalneochain.bookmanagement.controller;

import com.globalneochain.bookmanagement.entity.Book;
import com.globalneochain.bookmanagement.service.BookService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookService service;

    public BookController(BookService service) {
        this.service = service;
    }

    // CREATE
    @PostMapping
    public Book addBook(@RequestBody Book book) {
        return service.saveBook(book);
    }

    // READ ALL
    @GetMapping
    public List<Book> getBooks() {
        return service.getAllBooks();
    }

    // READ BY ID
    @GetMapping("/{id}")
    public Book getBook(@PathVariable Long id) {
        return service.getBookById(id);
    }

    // UPDATE
    @PutMapping("/{id}")
    public Book updateBook(@PathVariable Long id, @RequestBody Book book) {
        return service.updateBook(id, book);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String deleteBook(@PathVariable Long id) {
        service.deleteBook(id);
        return "Book deleted successfully";
    }
}
