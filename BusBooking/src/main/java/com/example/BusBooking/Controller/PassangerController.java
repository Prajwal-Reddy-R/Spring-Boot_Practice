package com.example.BusBooking.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.BusBooking.Service.PassangerService;
import com.example.BusBooking.Entity.Passanger;
import org.springframework.web.bind.annotation.PathVariable;
import java.util.List;


@RequestMapping ("/passanger")
@RestController
public class PassangerController {
    @Autowired 
    PassangerService passangerService;

    @PostMapping("/insert")
    public Passanger insert(@RequestBody Passanger passanger) {
        return passangerService.insert(passanger);
    }

    @PostMapping("/insertAll")
    public List<Passanger> insertAll(@RequestBody List<Passanger> passangers) {
        return passangerService.insertAll(passangers);
    }

    @GetMapping ("/getAll")
    public List<Passanger> getAll() {
        return passangerService.getAll();
    }

    @GetMapping ("/getById/{id}")
    public Passanger getById(@PathVariable int id) {
        return passangerService.getById(id);
    }

    @PutMapping ("/update/{id}")
    public String update(@PathVariable int id, @RequestBody Passanger passanger) {
        return passangerService.update(id, passanger);
    }

    @DeleteMapping ("/delete/{id}")
    public String delete(@PathVariable int id) {
        return passangerService.delete(id);
    }

    
}
