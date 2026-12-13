package com.example.Spring_Boot_Zepto.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor


public class Product {
    @Id
    private Integer pid;
    private String pname;
    private String pcategory;
    private Double pprice;
    

    
}
