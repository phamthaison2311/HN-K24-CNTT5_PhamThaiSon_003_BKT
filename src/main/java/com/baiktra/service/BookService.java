package com.baiktra.service;

import com.baiktra.model.Book;
import com.baiktra.repository.BookRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class BookService {
    @Autowired
    private BookRepository repository;

    public Page<Book> findAll(String keyword, Pageable pageable) {
        if (keyword != null && !keyword.isEmpty()) {
            return repository.searchBooks(keyword, pageable);
        }
        return repository.findAll(pageable);
    }

    public void save(Book book) {
        repository.save(book);
    }

    public Book findById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}