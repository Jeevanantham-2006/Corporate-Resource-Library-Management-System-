package com.examly.springapp.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import com.examly.springapp.model.BookCategory;
import com.examly.springapp.service.BookCategoryService;

@RestController
@RequestMapping("/api/book-categories")
public class BookCategoryController {

    @Autowired
    private BookCategoryService service;

    @PostMapping
    public ResponseEntity<?> create(@RequestBody(required = false) BookCategory category) {
        if (category == null) return ResponseEntity.badRequest().build();
        return new ResponseEntity<>(service.addCategory(category), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<?> getAll() {
        List<BookCategory> list = service.getAllCategories();
        if (list.isEmpty()) return ResponseEntity.noContent().build();
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        BookCategory cat = service.getCategoryById(id);
        if (cat == null)
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Book category not found");
        return ResponseEntity.ok(cat);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody BookCategory category) {
        BookCategory updated = service.updateCategory(id, category);
        if (updated == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public void delete() {
    }

    @GetMapping("/page/{page}/{size}")
    public Page<BookCategory> pagination(@PathVariable int page, @PathVariable int size) {
        return service.getCategoryPage(page, size);
    }
}
