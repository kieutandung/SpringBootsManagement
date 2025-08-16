package com.manage.restfulapipracticeexercise.model;

import jakarta.persistence.*;

@Entity
@Table(name = "busticket")
public class BusTicket {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long ticketId;
    private String customerName, busRoute, departureDate, seatNumber, price;

    public BusTicket(Long ticketId, String customerName, String busRoute, String departureDate, String seatNumber, String price) {
        this.ticketId = ticketId;
        this.customerName = customerName;
        this.busRoute = busRoute;
        this.departureDate = departureDate;
        this.seatNumber = seatNumber;
        this.price = price;
    }

    public BusTicket() {
    }

    public Long getTicketId() {
        return ticketId;
    }

    public void setTicketId(Long ticketId) {
        this.ticketId = ticketId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getBusRoute() {
        return busRoute;
    }

    public void setBusRoute(String busRoute) {
        this.busRoute = busRoute;
    }

    public String getDepartureDate() {
        return departureDate;
    }

    public void setDepartureDate(String departureDate) {
        this.departureDate = departureDate;
    }

    public String getSeatNumber() {
        return seatNumber;
    }

    public void setSeatNumber(String seatNumber) {
        this.seatNumber = seatNumber;
    }

    public String getPrice() {
        return price;
    }

    public void setPrice(String price) {
        this.price = price;
    }
}
