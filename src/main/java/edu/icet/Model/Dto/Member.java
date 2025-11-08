package edu.icet.Model.Dto;

import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@ToString

public class Member {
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
