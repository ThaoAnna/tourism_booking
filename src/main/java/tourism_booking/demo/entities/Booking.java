package tourism_booking.demo.entities;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Data
@Table(name = "bookings")

public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String customerName;
    private String customerEmail;
    private String customerPhone;

    @ManyToOne
    @JoinColumn(name = "destination_id")
    private Destination destination;

    private LocalDate bookingDate;
    private LocalDate travelDate;
    private Integer numberOfPeople;
    private Double totalPrice;
    private String status;


}
