package ss15.kiemtra.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;
import org.hibernate.annotations.Generated;
import org.hibernate.annotations.GeneratedColumn;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Entity
//@Table(name = "artwork")
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class Artwork {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank(message = "ko de trong")
    @Size (min = 5, max = 150, message = "title tu 5-150 ky tu")
    private String title;

    @NotBlank(message = "ko de trong")
    private String artist;

    @NotNull(message = "date ko dc de trong")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate date;

}
