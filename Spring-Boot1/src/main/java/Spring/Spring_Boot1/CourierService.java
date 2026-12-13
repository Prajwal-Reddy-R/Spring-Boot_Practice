package Spring.Spring_Boot1;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;
@Service

public class CourierService {

    @Autowired 
    CourierRepo courierRepo;

    public Courier addCourier(Courier courier){
        return courierRepo.save(courier);
    }
    public List<Courier> addAllCouriers(List<Courier> couriers){
        return courierRepo.saveAll(couriers);
    }
    public List<Courier> fetchAllCouriers(){
        return courierRepo.findAll();
    }
    public Courier fetchCourierById(Integer trackingid){
        return courierRepo.findById(trackingid).orElse(null);
    }
    public Courier updateCourier(Integer trackingid, Courier courier){
        Courier existingCourier = courierRepo.findById(trackingid).orElse(null);
        if(existingCourier != null){
            existingCourier.setSendername(courier.getSendername());
            existingCourier.setReceivername(courier.getReceivername());
            existingCourier.setPickupAddress(courier.getPickupAddress());
            existingCourier.setDeliveryAddress(courier.getDeliveryAddress());
            existingCourier.setParcelweight(courier.getParcelweight());
            existingCourier.setDeliveryStatus(courier.getDeliveryStatus());
            return courierRepo.save(existingCourier);
        } else {
            return null;
        }
    }

    public void deleteCourier(Integer trackingid){
        courierRepo.deleteById(trackingid);
    }


    
}
