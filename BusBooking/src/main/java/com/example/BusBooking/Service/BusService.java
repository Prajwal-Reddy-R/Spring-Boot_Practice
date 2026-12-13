package com.example.BusBooking.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.BusBooking.Entity.Bus;
import com.example.BusBooking.Repo.BusRepo;
import java.util.List;



@Service 
public class BusService {

    @Autowired 
    BusRepo busRepo;

    public Bus insert(Bus bus) {
        return busRepo.save(bus);
    }

    public List<Bus> insertAll(List<Bus> buses) {
        return busRepo.saveAll(buses);
    }

    public List<Bus> getAll() {
        return busRepo.findAll();
    }

    public Bus getById(int id) {
        return busRepo.findById(id).orElse(null);
    }

    public String update(int id, Bus bus) {
        if (!busRepo.existsById(id)) {
            return "Bus not found";
        }
        busRepo.save(bus);
        return "Bus updated successfully";
    }

    public String delete(int id) {
        if (!busRepo.existsById(id)) {
            return "Bus not found";
        }
        busRepo.deleteById(id);
        return "Bus deleted successfully";
    }
}

    

