package com.example.Spring_Boot_Zepto.Repo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.Spring_Boot_Zepto.Entity.Consumer;

@Repository 
public interface ConsumerRepo extends JpaRepository<Consumer,Integer>{
    
}
