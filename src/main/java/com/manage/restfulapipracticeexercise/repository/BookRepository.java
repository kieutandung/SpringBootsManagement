package com.manage.restfulapipracticeexercise.repository;

import com.manage.restfulapipracticeexercise.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookRepository extends JpaRepository<Book,Long> {
    Iterable<Book> findByTitle(String title);
}
