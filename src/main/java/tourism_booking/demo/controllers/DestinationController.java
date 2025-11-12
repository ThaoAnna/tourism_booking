package tourism_booking.demo.controllers;

import org.springframework.web.bind.annotation.*;
import tourism_booking.demo.entities.Destination;
import tourism_booking.demo.services.DestinationService;

import java.util.List;

@RestController
@RequestMapping("/api/destinations")
@CrossOrigin(origins = "http://localhost:3000")
public class DestinationController {
    private final DestinationService service;

    public DestinationController(DestinationService service) {
        this.service = service;
    }

    @GetMapping
    public List<Destination> getAllDestinations() {
        return service.getAllDestinations();
    }

    @GetMapping("/{id}")
    public Destination getDestination(@PathVariable Long id) {
        return service.getDestinationById(id);
    }

    @GetMapping("/search")
    public List<Destination> searchDestinations(@RequestParam String query) {
        return service.searchByName(query);
    }

    @GetMapping("/category/{category}")
    public List<Destination> getByCategory(@PathVariable String category) {
        return service.filterByCategory(category);
    }

    @PostMapping
    public Destination createDestination(@RequestBody Destination destination) {
        return service.createDestination(destination);
    }
}
