package com.manage.restfulapipracticeexercise.repository;

import com.manage.restfulapipracticeexercise.model.BusTicket;
import com.manage.restfulapipracticeexercise.model.Classroom;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BusTicketRepository extends JpaRepository<BusTicket,Long> {
    Iterable<BusTicket> findByCustomerName(String name);

}
