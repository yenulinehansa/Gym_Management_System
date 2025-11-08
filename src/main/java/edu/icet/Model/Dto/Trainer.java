package edu.icet.Model.Dto;

import lombok.*;

import java.time.LocalDate;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@ToString

public class Trainer {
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
