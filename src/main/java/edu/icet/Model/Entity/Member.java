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
public class Member {
    @Id
    private String id;
    private String name;
    private String email;
    private String address;
    private LocalDate Dob;
    private double BMI;
    private String TelNo;
    private double registrationfee;
    private double subscription;


}
