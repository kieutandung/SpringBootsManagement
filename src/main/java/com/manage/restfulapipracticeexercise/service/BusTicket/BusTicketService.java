package com.manage.restfulapipracticeexercise.service.BusTicket;

import com.manage.restfulapipracticeexercise.model.BusTicket;
import com.manage.restfulapipracticeexercise.repository.BusTicketRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class BusTicketService implements IBusTicketService{
    @Autowired
    private BusTicketRepository busTicketRepository;

    @Override
    public Iterable<BusTicket> findByCustomerName(String name) {
        return busTicketRepository.findByCustomerName(name);
    }

    @Override
    public Iterable<BusTicket> findAll() {
        return busTicketRepository.findAll();
    }

    @Override
    public Optional<BusTicket> findById(Long id) {
        return busTicketRepository.findById(id);
    }

    @Override
    public BusTicket save(BusTicket t) {
        return busTicketRepository.save(t);
    }

    @Override
    public void remove(Long id) {
        busTicketRepository.deleteById(id);
    }
}
