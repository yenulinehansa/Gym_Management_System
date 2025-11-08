package edu.icet.Model.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.*;

import java.time.LocalDate;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@ToString

@Entity
public class Schedule {
    @Id
    private String id;
    private LocalDate startdate;
    private LocalDate enddate;
    private String timeduration;

}
