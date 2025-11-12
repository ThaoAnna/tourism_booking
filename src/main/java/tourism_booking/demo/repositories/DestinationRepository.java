package tourism_booking.demo.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tourism_booking.demo.entities.Destination;

import java.util.List;

@Repository
public interface DestinationRepository  extends JpaRepository<Destination, Long> {
    List<Destination> findByCountry(String country);
    List<Destination> findByCategory(String category);
    List<Destination> findByNameContainingIgnoreCase(String name);
}
