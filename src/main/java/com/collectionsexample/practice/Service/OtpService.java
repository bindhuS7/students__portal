//package com.collectionsexample.practice.Service;
//
//import com.twilio.rest.api.v2010.account.Message;
//import com.twilio.type.PhoneNumber;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.stereotype.Service;
//
//import java.util.HashMap;
//import java.util.Random;
//
//@Service
//public class OtpService {
//
//    @Value("${twilio.mobile.no}")
//    private String twilioPhoneNo;
//
//    HashMap<String,String>hash=new HashMap<>();
//
//    public String sentOtp(String phoneNo){
//        String otp=generateOtp();
//        Message.creator(new PhoneNumber(phoneNo),new PhoneNumber(twilioPhoneNo),otp).create();
//        hash.put(phoneNo,otp);
//        return "otp sent successfully";
//    }
//
//    public String verifyOtp(String phoneNo,String otp){
//
//        if(otp.equals(hash.get(phoneNo))){
//            hash.remove(phoneNo);
//            return "otp verified successfully";
//        }
//        return "otp verification is failed";
//    }
//
//    public String generateOtp() {
//        return String.valueOf(100000+ new Random().nextInt(900000));
//    }
//
//
//
//}
