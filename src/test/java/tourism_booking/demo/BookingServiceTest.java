package tourism_booking.demo;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tourism_booking.demo.dto.BookingRequest;
import tourism_booking.demo.entities.Booking;
import tourism_booking.demo.entities.Destination;
import tourism_booking.demo.repositories.BookingRepository;
import tourism_booking.demo.repositories.DestinationRepository;
import tourism_booking.demo.services.BookingService;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class BookingServiceTest {

    @Mock
    private BookingRepository bookingRepository;

    @Mock
    private DestinationRepository destinationRepository;

    @InjectMocks
    private BookingService bookingService;

    private Destination destination;

    @BeforeEach
    void setUp() {
        destination = new Destination();
        destination.setId(1L);
        destination.setPrice(100.0);
        destination.setDuration(5);
    }

    @Test
    void totalPriceIncludesPricePeopleAndDuration() {
        when(destinationRepository.findById(1L)).thenReturn(Optional.of(destination));
        when(bookingRepository.save(any(Booking.class))).thenAnswer(invocation -> invocation.getArgument(0));

        BookingRequest request = new BookingRequest();
        request.setCustomerName("John");
        request.setCustomerEmail("john@example.com");
        request.setCustomerPhone("123");
        request.setDestinationId(1L);
        request.setTravelDate(LocalDate.now().plusDays(30));
        request.setNumberOfPeople(2);

        Booking booking = bookingService.createBooking(request);

        assertEquals(1000.0, booking.getTotalPrice());
    }
}
