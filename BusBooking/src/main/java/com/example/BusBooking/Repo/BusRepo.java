package com.example.BusBooking.Repo;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.BusBooking.Entity.Bus;

@Repository 
public interface BusRepo extends JpaRepository<Bus, Integer> {
    
}
