package com.examly.springapp.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import com.examly.springapp.model.Book;
import com.examly.springapp.repository.BookRepo;

@RestController
@RequestMapping("/api/books")
public class BookController {

    @Autowired
    private BookRepo repo;

    @PostMapping
    public ResponseEntity<Book> add(@RequestBody Book book) {
        return new ResponseEntity<>(repo.save(book), HttpStatus.CREATED);
    }

    @GetMapping
    public List<Book> getAll() {
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Book> getById(@PathVariable Long id) {
        return repo.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Book> update(@PathVariable Long id, @RequestBody Book book) {
        book.setBookId(id);
        return ResponseEntity.ok(repo.save(book));
    }

    @GetMapping("/title/{title}")
    public ResponseEntity<?> getByTitle(@PathVariable String title) {
        List<Book> books = repo.findByTitle(title);
        if (books.isEmpty())
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No book found with title: " + title);
        return ResponseEntity.ok(books);
    }

    @GetMapping("/category/{name}")
    public List<Book> getByCategory(@PathVariable String name) {
        return repo.findByBookCategory_CategoryName(name);
    }
}
