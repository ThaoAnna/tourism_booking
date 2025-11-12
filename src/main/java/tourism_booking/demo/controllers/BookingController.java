package tourism_booking.demo.controllers;


import org.springframework.web.bind.annotation.*;
import tourism_booking.demo.dto.BookingRequest;
import tourism_booking.demo.entities.Booking;
import tourism_booking.demo.services.BookingService;

import java.util.List;

@RestController
@RequestMapping("/api/bookings")
@CrossOrigin(origins = "http://localhost:3000")
public class BookingController {
private final BookingService service;

public BookingController(BookingService service) {
    this.service = service;
}

@PostMapping
public Booking createBooking(@RequestBody BookingRequest request) {
    return service.createBooking(request);
}

@GetMapping("/customer/{email}")
    public List<Booking>getCustomerBookings(@PathVariable String email) {
    return service.getBookingByEmail(email);
}

@GetMapping
    public List<Booking> getAllBookings() {
    return service.getAllBookings();
}
}
