package com.example.Spring_Boot_Zepto.Service;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import com.example.Spring_Boot_Zepto.Entity.Consumer;
import com.example.Spring_Boot_Zepto.Repo.ConsumerRepo;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;

@Service
public class ConsumerService {
    @Autowired
    ConsumerRepo consumerRepo;
    public Consumer insert(Consumer consumer){
        return consumerRepo.save(consumer);
    }

    public List<Consumer> insertAll(List<Consumer> consumer){
        return consumerRepo.saveAll(consumer);
    }

    public List<Consumer> fetchAll(){
        return consumerRepo.findAll();
    }

    public Consumer fetchById(Integer id){
        return consumerRepo.findById(id).orElse(null);
    }
}
