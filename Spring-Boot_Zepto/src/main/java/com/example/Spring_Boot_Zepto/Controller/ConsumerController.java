package com.example.Spring_Boot_Zepto.Controller;
import com.example.Spring_Boot_Zepto.Entity.Consumer;
import com.example.Spring_Boot_Zepto.Service.ConsumerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PathVariable;
import java.util.List;


@RestController
@RequestMapping ("/consumer")
public class ConsumerController {
    @Autowired
    ConsumerService consumerService;

    @PostMapping("/insert")
    public Consumer insert(@RequestBody Consumer consumer){
        return consumerService.insert(consumer);
    }

    @PostMapping("/insertAll")
    public List<Consumer> insertAll(@RequestBody List<Consumer> consumer){
        return consumerService.insertAll(consumer);
    }

    @GetMapping ("/fetch")
    public List<Consumer> fetchAll(){
        return consumerService.fetchAll();
    }

    @GetMapping ("/fetch/{id}")
    public Consumer fetchById(@PathVariable Integer id){
        return consumerService.fetchById(id);
    }

    

   
    
    



}