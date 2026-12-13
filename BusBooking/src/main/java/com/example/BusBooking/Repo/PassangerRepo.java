package com.example.BusBooking.Repo;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.BusBooking.Entity.Passanger;

@Repository
public interface PassangerRepo extends JpaRepository<Passanger, Integer> {

    
}
