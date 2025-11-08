package edu.icet.Model.Dto;

import lombok.*;

import java.time.LocalDate;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@ToString

public class Payment {
    private String id;
    private double amount;
    private LocalDate payDate;


}
