package com.example.BusBooking.Repo;

import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.BusBooking.Entity.Book;

@Repository
public interface BookRepo extends JpaRepository<Book, Integer> {
    
}
