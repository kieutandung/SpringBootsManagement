package com.manage.restfulapipracticeexercise.service.Book;

import com.manage.restfulapipracticeexercise.model.Book;
import com.manage.restfulapipracticeexercise.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;
@Service
public class BookService implements IBookService {
    @Autowired
    private BookRepository bookRepository;
    @Override
    public Iterable<Book> findAll() {
        return bookRepository.findAll();
    }

    @Override
    public Optional<Book> findById(Long id) {
        return bookRepository.findById(id);
    }

    @Override
    public Book save(Book t) {
        bookRepository.save(t);
        return t;
    }

    @Override
    public void remove(Long id) {
        bookRepository.deleteById(id);
    }

    @Override
    public Iterable<Book> findByName(String name) {
        return bookRepository.findByTitle(name);
    }
}
