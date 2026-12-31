package com.example.SpringAppProperties;

import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Value;

@Component
public class Payment {

    // @Value("${Payment.type:Razorpay}")
    // private String type;

    // @Value("${Payment.retryCOunt}")
    // private int retryCOunt;

    //or
    // public Payment(@Value("${Payment.type}") String type, @Value("${Payment.retryCOunt}") int retryCOunt) {
    //     this.type = type;
    //     this.retryCOunt = retryCOunt;
    // }

    // public String getType() {
    //     return type;
    // }

    // public void setType(String type) {
    //     this.type = type;
    // }

    // public int getRetryCOunt() {
    //     return retryCOunt;
    // }

    // public void setRetryCOunt(int retryCOunt) {
    //     this.retryCOunt = retryCOunt;
    // }

    private PaymentProps paymentProps;

    public Payment(PaymentProps paymentProps){
        this.paymentProps=paymentProps;
    }

    public String getType() {
        return paymentProps.getType();
    }
    
    public int getCount() {
        return paymentProps.getCount();
    }
    

    public boolean isEnable(){
    return paymentProps.isEnable();
   }
   
    public int getTimeout() {
        return paymentProps.getTimeout();
    }

    public void print(){
        System.out.println(getType());
		System.out.println(getCount());
		System.out.println(isEnable());
		System.out.println(getTimeout());
    }




}
