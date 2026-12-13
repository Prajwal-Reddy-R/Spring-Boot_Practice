package com.example.BusBooking.Repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.BusBooking.Entity.Payment;

@Repository 
public interface PaymentRepo extends JpaRepository<Payment, Integer> {
    
}
