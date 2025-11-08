package edu.icet.Model.Dto;

import lombok.*;
import org.springframework.cglib.core.Local;

import java.time.LocalDate;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@ToString

public class Schedule {
    private String id;
    private LocalDate startdate;
    private LocalDate enddate;
    private String timeduration;


}
