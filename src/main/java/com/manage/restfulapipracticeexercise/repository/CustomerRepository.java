package com.manage.restfulapipracticeexercise.repository;

import com.manage.restfulapipracticeexercise.model.Book;
import com.manage.restfulapipracticeexercise.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer,Long> {
    Iterable<Customer> findByFullName(String name);
}
