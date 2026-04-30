package pl.coderslab.reservationsystem.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name = "accomodations")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Accommodation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String description;
    private Double price_per_day;
    private String location;

    @ManyToOne
    @JoinColumn(name = "festival_id")
    private Festival festival;

    @OneToMany(mappedBy = "accommodation")
    private List<Reservation> reservations;

    @OneToMany(mappedBy = "accommodation")
    private List<Review> reviews;

}
