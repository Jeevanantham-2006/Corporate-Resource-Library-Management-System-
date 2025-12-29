package com.examly.springapp.service;

import com.examly.springapp.model.Book;
import com.examly.springapp.repository.BookRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class BookServiceImpl implements BookService {
    
    @Autowired
    private BookRepo bookRepo;
    
    @Override
    public Book addBook(Book book) {
        return bookRepo.save(book);
    }
    
    @Override
    public List<Book> getAllBooks() {
        return bookRepo.findAll();
    }
    
    @Override
    public Optional<Book> getBookById(Long id) {
        return bookRepo.findById(id);
    }
    
    @Override
    public Book updateBook(Long id, Book book) {
        book.setBookId(id);
        return bookRepo.save(book);
    }
}
