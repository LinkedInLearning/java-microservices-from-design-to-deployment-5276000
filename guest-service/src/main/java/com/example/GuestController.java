package com.example;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@RestController
@RequestMapping("/guests")
public class GuestController {

    private final RestTemplate restTemplate = new RestTemplate();

    private final GuestRepository guestRepository;

    public GuestController(GuestRepository guestRepository) {
        this.guestRepository = guestRepository;
    }

    @PostMapping
    public Guest createGuest(@RequestBody Guest guest) {
        return guestRepository.save(guest);
    }

    @GetMapping("/{id}")
    public Guest getGuestById(@PathVariable Long id) {
        var guest = guestRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Guest not found"));

        var url = "http://localhost:8081/bookings/" + id;
        var bookings = restTemplate.getForObject(url, BookingDto[].class);
        guest.setBookings(bookings != null ? List.of(bookings) : List.of());

        return guest;
    }


}
