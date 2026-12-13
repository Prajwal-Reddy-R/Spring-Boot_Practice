package com.example.BusBooking.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.BusBooking.Entity.Payment;
import com.example.BusBooking.Repo.PaymentRepo;
import com.example.BusBooking.Service.PaymentService;

@Service
public class PaymentService {
    @Autowired 
    PaymentRepo paymentRepo;

    public Payment insert(Payment payment) {
        return paymentRepo.save(payment);
    }

    public List<Payment> insertAll(List<Payment> payment) {
        return paymentRepo.saveAll(payment);
    }

    public List<Payment> getAll() {
        return paymentRepo.findAll();
    }

    public Payment getById(int id) {
        return paymentRepo.findById(id).orElse(null);
    }

    public String update(int id, Payment payment) {
        if (!paymentRepo.existsById(id)) {
            return "Payment not found";
        }
        paymentRepo.save(payment);
        return "Payment updated successfully";
    }

    public String delete(int id) {
        if (!paymentRepo.existsById(id)) {
            return "Payment not found";
        }
        paymentRepo.deleteById(id);
        return "Payment deleted successfully";
    }
}
