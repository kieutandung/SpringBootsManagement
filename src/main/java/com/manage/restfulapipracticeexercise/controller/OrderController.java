package com.manage.restfulapipracticeexercise.controller;

import com.manage.restfulapipracticeexercise.model.Book;
import com.manage.restfulapipracticeexercise.model.Order;
import com.manage.restfulapipracticeexercise.service.Order.IOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/order")
public class OrderController {
    @Autowired
    private IOrderService orderService;
    @GetMapping
    public ResponseEntity<Iterable<Order>> findAll(){
        List<Order> orders = (List<Order>) orderService.findAll();
        if (orders.isEmpty()){
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }else {
            return new ResponseEntity<>(orders,HttpStatus.OK);
        }
    }
    @PostMapping("/add")
    public ResponseEntity<Order> add(@RequestBody Order order) {
        Optional<Order> save = Optional.ofNullable(orderService.save(order));
        if (save.isPresent()) {
            return new ResponseEntity<>(save.get(), HttpStatus.CREATED);
        } else {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Order> update(@PathVariable Long id, @RequestBody Order order) {
        Optional<Order> update = orderService.findById(id);
        if (update.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        order.setOrderId(id);
        Order updateOrder = orderService.save(order);
        return new ResponseEntity<>(updateOrder, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (orderService.findById(id).isPresent()) {
            orderService.remove(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @GetMapping("/search")
    public ResponseEntity<List<Order>> search(@RequestParam Long id) {
        List<Order> orders = (List<Order>) orderService.findByOrderId(id);
        if (orders.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(orders, HttpStatus.OK);
    }
    @GetMapping("/{id}")
    public ResponseEntity<Order> getDetails(@PathVariable Long id) {
        Optional<Order> order = orderService.findById(id);
        if (order.isPresent()) {
            return new ResponseEntity<>(order.get(), HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
