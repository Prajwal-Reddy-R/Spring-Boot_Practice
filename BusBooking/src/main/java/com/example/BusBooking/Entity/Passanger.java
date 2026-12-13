package com.example.BusBooking.Entity;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor 
@AllArgsConstructor 
@Data 

@Entity
public class Passanger {

    @Id
    @GeneratedValue
    private Integer passangerId;
    private String passangerName;
    private String passangerPhone;
    private String passangerGender;
    private Integer age;


    
}
