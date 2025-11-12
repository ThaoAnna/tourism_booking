package tourism_booking.demo.services;

import org.springframework.stereotype.Service;
import tourism_booking.demo.entities.Destination;
import tourism_booking.demo.repositories.DestinationRepository;

import java.util.List;

@Service
public class DestinationService {
    private final DestinationRepository repository;

    public DestinationService(DestinationRepository repository){
        this.repository = repository;
    }

    public List<Destination> getAllDestinations() {
        return repository.findAll();
    }

    public Destination getDestinationById(Long id) {
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Destination not found"));
    }

    public List<Destination> searchByName(String name) {
        return repository.findByNameContainingIgnoreCase(name);
    }

    public List<Destination> filterByCategory(String category) {
        return repository.findByCategory(category);
    }

    public Destination createDestination(Destination destination) {
        return repository.save(destination);
    }
}
