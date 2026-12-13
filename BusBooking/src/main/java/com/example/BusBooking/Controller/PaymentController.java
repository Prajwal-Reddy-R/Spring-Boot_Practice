package com.example.BusBooking.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.BusBooking.Entity.Payment;
import com.example.BusBooking.Service.PaymentService;

@RestController
@RequestMapping("/payment")
public class PaymentController {

    @Autowired
     PaymentService paymentService;

    @PostMapping("/insert")
    public Payment insert(@RequestBody Payment payment) {
        return paymentService.insert(payment);
    }

    @PostMapping("/insertAll")
    public List<Payment> insertAll(@RequestBody List<Payment> payments) {
        return paymentService.insertAll(payments);
    }

    @GetMapping("/getAll")
    public List<Payment> getAll() {
        return paymentService.getAll();
    }

    @GetMapping("/getById/{id}")
    public Payment getById(@PathVariable int id) {
        return paymentService.getById(id);
    }

    @PutMapping("/update/{id}")
    public String update(@PathVariable int id,
                         @RequestBody Payment payment) {
        return paymentService.update(id, payment);
    }

    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable int id) {
        return paymentService.delete(id);
    }
}