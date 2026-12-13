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
public class Payment {

    @Id
    @GeneratedValue
    private Integer paymentId;
    private String paymentMode;
    private String paymentStatus;
    private Integer busId;

   
    
}



