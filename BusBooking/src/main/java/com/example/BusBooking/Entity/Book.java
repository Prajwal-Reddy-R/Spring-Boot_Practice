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
public class Book {

    @Id
    @GeneratedValue
    private Integer bookId;
    private Integer passangerId;
    private Integer busId;
    private String source;
    private String destination;
    private double price;
    private String date;


    
}


