//package com.collectionsexample.practice.configuration;
//
//import com.twilio.Twilio;
//import jakarta.annotation.PostConstruct;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.context.annotation.Configuration;
//
//@Configuration
//public class TwilioConfiguration {
//
//
//    @Value("${twilio.account.sid}")
//    private String account_sid;
//    @Value("twilio.auth.token")
//    private String auth_token;
//
//    @PostConstruct
//    public void init(){
//        Twilio.init(account_sid,auth_token);
//    }
//}
