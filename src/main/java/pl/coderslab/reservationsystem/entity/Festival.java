package pl.coderslab.reservationsystem.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.cglib.core.Local;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "festivals")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Festival {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String description;
    private LocalDate start_date;
    private LocalDate end_date;
    private String location;

    @OneToMany(mappedBy = "festival")
    private List<Accommodation> accommodations;

    @OneToMany(mappedBy = "festival")
    private List<Review> reviews;

}
