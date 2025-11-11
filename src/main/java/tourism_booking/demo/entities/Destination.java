package tourism_booking.demo.entities;
import jakarta.persistence.*;
import lombok.Data;
import lombok.Generated;

@Entity
@Data
@Table(name = "destination")

public class Destination {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String country;

    @Column(length = 1000)
    private String description;

    private String imageUrl;
    private Double price;
    private String category;
    private Integer duration;

}
