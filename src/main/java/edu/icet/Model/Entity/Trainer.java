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
public class Trainer {
    @Id
    private String id;
    private String name;
    private String address;
    private double salary;
    private String TelNo;
    private  String email;
    private LocalDate Dob;
    private int experienceyear;
    private String qualifications;


}
