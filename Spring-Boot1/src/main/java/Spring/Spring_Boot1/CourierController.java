package Spring.Spring_Boot1;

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

@RestController
@RequestMapping("/couriers")
public class CourierController {

    @Autowired
    CourierService courierService;

    @PostMapping("/add")
    public Courier addCourier(@RequestBody Courier courier){
        return courierService.addCourier(courier);
    }

    @PostMapping("/addAll")
    public List<Courier> addAllCouriers(@RequestBody List<Courier> couriers){
        return courierService.addAllCouriers(couriers);
    }

    @GetMapping("/fetch")
    public List<Courier> fetchAllCouriers(){
        return courierService.fetchAllCouriers();
    }

    @GetMapping("/fetch/{trackingid}")
    public Courier fetchCourierById(@PathVariable Integer trackingid){
        return courierService.fetchCourierById(trackingid);
    }

    @PutMapping("/update/{trackingid}")
    public Courier updateCourier(
            @PathVariable Integer trackingid,
            @RequestBody Courier courier){
        return courierService.updateCourier(trackingid, courier);
    }

    @DeleteMapping("/delete/{trackingid}")
    public String deleteCourier(@PathVariable Integer trackingid){
        Courier courier = courierService.fetchCourierById(trackingid);

        if(courier != null){
            courierService.deleteCourier(trackingid);
            return "Courier with tracking ID " + trackingid + " has been deleted.";
        }

        return "Courier with tracking ID " + trackingid + " not found.";
    }
}