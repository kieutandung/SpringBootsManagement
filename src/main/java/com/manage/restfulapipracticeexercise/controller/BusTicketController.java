package com.manage.restfulapipracticeexercise.controller;

import com.manage.restfulapipracticeexercise.model.Book;
import com.manage.restfulapipracticeexercise.model.BusTicket;
import com.manage.restfulapipracticeexercise.service.BusTicket.IBusTicketService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/bus-ticket")
public class BusTicketController {
    @Autowired
    private IBusTicketService busTicketService;
    @GetMapping
    public ResponseEntity<Iterable<BusTicket>> findAll(){
        List<BusTicket> busTickets = (List<BusTicket>) busTicketService.findAll();
        if (busTickets.isEmpty()){
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }else {
            return new ResponseEntity<>(busTickets,HttpStatus.OK);
        }
    }
    @PostMapping("/add")
    public ResponseEntity<BusTicket> add(@RequestBody BusTicket busTicket) {
        Optional<BusTicket> savedBusTicket = Optional.ofNullable(busTicketService.save(busTicket));
        if (savedBusTicket.isPresent()) {
            return new ResponseEntity<>(savedBusTicket.get(), HttpStatus.CREATED);
        } else {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<BusTicket> update(@PathVariable Long id, @RequestBody BusTicket busTicket) {
        Optional<BusTicket> existingBusTicket = busTicketService.findById(id);
        if (existingBusTicket.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        busTicket.setTicketId(id);
        BusTicket updatedBusTicket = busTicketService.save(busTicket);
        return new ResponseEntity<>(updatedBusTicket, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (busTicketService.findById(id).isPresent()) {
            busTicketService.remove(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @GetMapping("/search")
    public ResponseEntity<List<BusTicket>> search(@RequestParam String title) {
        List<BusTicket> busTickets = (List<BusTicket>) busTicketService.findByCustomerName(title);
        if (busTickets.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(busTickets, HttpStatus.OK);
    }
    @GetMapping("/{id}")
    public ResponseEntity<BusTicket> getDetails(@PathVariable Long id) {
        Optional<BusTicket> busTicket = busTicketService.findById(id);
        if (busTicket.isPresent()) {
            return new ResponseEntity<>(busTicket.get(), HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
