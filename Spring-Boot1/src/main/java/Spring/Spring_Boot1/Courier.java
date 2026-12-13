package Spring.Spring_Boot1;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Courier {

    @Id
    private Integer trackingid;
    private String sendername;
    private String receivername;
    private String pickupAddress;
    private String deliveryAddress;
    private Double parcelweight;
    private String deliveryStatus;

   public Courier(){
} 

 public Courier(Integer trackingid, String sendername, String receivername, String pickupAddress, String deliveryAddress, Double parcelweight, String deliveryStatus) {
        this.trackingid = trackingid;
        this.sendername = sendername;
        this.receivername = receivername;
        this.pickupAddress = pickupAddress;
        this.deliveryAddress = deliveryAddress;
        this.parcelweight = parcelweight;
        this.deliveryStatus = deliveryStatus;
    }

 
public Integer getTrackingid() {
        return trackingid;
    }

    public void setTrackingid(Integer trackingid) {
        this.trackingid = trackingid;
    }

    public String getSendername() {
        return sendername;
    }

    public void setSendername(String sendername) {
        this.sendername = sendername;
    }

    public String getReceivername() {
        return receivername;
    }

    public void setReceivername(String receivername) {
        this.receivername = receivername;
    }

    public String getPickupAddress() {
        return pickupAddress;
    }

    public void setPickupAddress(String pickupAddress) {
        this.pickupAddress = pickupAddress;
    }

    public String getDeliveryAddress() {
        return deliveryAddress;
    }

    public void setDeliveryAddress(String deliveryAddress) {
        this.deliveryAddress = deliveryAddress;
    }

    public Double getParcelweight() {
        return parcelweight;
    }

    public void setParcelweight(Double parcelweight) {
        this.parcelweight = parcelweight;
    }

    public String getDeliveryStatus() {
        return deliveryStatus;
    }

    public void setDeliveryStatus(String deliveryStatus) {
        this.deliveryStatus = deliveryStatus;
    }
}