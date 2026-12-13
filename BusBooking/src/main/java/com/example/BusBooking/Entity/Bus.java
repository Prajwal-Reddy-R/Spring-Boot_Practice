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
public class Bus {

    @Id
    @GeneratedValue
    private Integer busId;
    private Integer passangerId;
    private String busName;
    private String busType;
    private Integer seatType;
   
    
}


