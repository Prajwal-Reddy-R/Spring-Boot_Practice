package com.example.BusBooking.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.BusBooking.Repo.PassangerRepo;
import com.example.BusBooking.Entity.Passanger;
import java.util.List;

@Service
public class PassangerService {
    @Autowired 
    PassangerRepo passangerRepo;

    public Passanger insert(Passanger passanger) {
        return passangerRepo.save(passanger);
    }

    public List<Passanger> insertAll(List<Passanger> passangers) {
        return passangerRepo.saveAll(passangers);
    }

    public List<Passanger> getAll() {
        return passangerRepo.findAll();
    }

    public Passanger getById(int id) {
        return passangerRepo.findById(id).orElse(null);
    }

    public String update(int id, Passanger passanger) {
        if (!passangerRepo.existsById(id)) {
            return "Passanger not found";
        }
        passangerRepo.save(passanger);
        return "Passanger updated successfully";
    }

    public String delete(int id) {
        if (!passangerRepo.existsById(id)) {
            return "Passanger not found";
        }
        passangerRepo.deleteById(id);
        return "Passanger deleted successfully";
    }
}
