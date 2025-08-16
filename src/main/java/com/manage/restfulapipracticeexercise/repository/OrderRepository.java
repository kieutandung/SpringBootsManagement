package com.manage.restfulapipracticeexercise.repository;

import com.manage.restfulapipracticeexercise.model.Order;
import com.manage.restfulapipracticeexercise.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderRepository extends JpaRepository<Order,Long> {
    Iterable<Order> findByOrderId(Long id);
}
