package com.example.BusBooking.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.BusBooking.Entity.Bus;
import com.example.BusBooking.Service.BusService;

@RestController
@RequestMapping("/bus")
public class BusController {

    @Autowired
    private BusService busService;

    @PostMapping("/insert")
    public Bus insert(@RequestBody Bus bus) {
        return busService.insert(bus);
    }

    @PostMapping("/insertAll")
    public List<Bus> insertAll(@RequestBody List<Bus> bus) {
        return busService.insertAll(bus);
    }

    @GetMapping("/getAll")
    public List<Bus> getAll() {
        return busService.getAll();
    }

    @GetMapping("/getById/{id}")
    public Bus getById(@PathVariable int id) {
        return busService.getById(id);
    }

    @PutMapping("/update/{id}")
    public String update(@PathVariable int id, @RequestBody Bus bus) {
        return busService.update(id, bus);
    }

    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable int id) {
        return busService.delete(id);
    }
}