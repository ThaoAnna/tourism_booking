package tourism_booking.demo.services;


import org.springframework.stereotype.Service;
import tourism_booking.demo.entities.Booking;
import tourism_booking.demo.entities.Destination;
import tourism_booking.demo.repositories.BookingRepository;
import tourism_booking.demo.repositories.DestinationRepository;
import tourism_booking.demo.dto.BookingRequest;

import java.time.LocalDate;
import java.util.List;

@Service
public class BookingService {
private final BookingRepository bookingRepository;
private final DestinationRepository destinationRepository;

public BookingService(BookingRepository bookingRespository, DestinationRepository destinationRepository) {
    this.bookingRepository = bookingRespository;
    this.destinationRepository = destinationRepository;
}

public Booking createBooking(BookingRequest request) {
    Destination destination = destinationRepository.findById(request.getDestinationId())
            .orElseThrow(() -> new RuntimeException("Destination not found"));

    Booking booking = new Booking();
    booking.setCustomerName(request.getCustomerName());
    booking.setCustomerEmail(request.getCustomerEmail());
    booking.setCustomerPhone(request.getCustomerPhone());
    booking.setDestination(destination);
    booking.setBookingDate(LocalDate.now());
    booking.setTravelDate(request.getTravelDate());
    booking.setNumberOfPeople(request.getNumberOfPeople());
    booking.setTotalPrice(destination.getPrice() * request.getNumberOfPeople() * destination.getDuration());
    booking.setStatus("confirmed");

    return bookingRepository.save(booking);

}

public List<Booking> getBookingByEmail(String email) {
    return bookingRepository.findByCustomerEmail(email);
}

public List<Booking> getAllBookings() {
    return bookingRepository.findAll();
}

}
