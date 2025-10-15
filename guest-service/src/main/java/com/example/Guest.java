package com.example;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class Guest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Transient
    private List<BookingDto> bookings;

    public Long getId() {
        return id;

    }
    public String getName() {
        return name;
    }

    @Transient
    public List<BookingDto> getBookings() {
        return bookings;
    }

    public void setBookings(List<BookingDto> bookings) {
        this.bookings = bookings;
    }
}
