package com.manage.restfulapipracticeexercise.service.Order;

import com.manage.restfulapipracticeexercise.model.Order;
import com.manage.restfulapipracticeexercise.model.Student;
import com.manage.restfulapipracticeexercise.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class OrderService implements IOrderService{
    @Autowired
    private OrderRepository orderRepository;
    @Override
    public Iterable<Order> findAll() {
        return orderRepository.findAll();
    }

    @Override
    public Optional<Order> findById(Long id) {
        return orderRepository.findById(id);
    }

    @Override
    public Order save(Order t) {
        return orderRepository.save(t);
    }

    @Override
    public void remove(Long id) {
        orderRepository.findById(id);
    }

    @Override
    public Iterable<Order> findByOrderId(Long id) {
        return orderRepository.findByOrderId(id);
    }
}
