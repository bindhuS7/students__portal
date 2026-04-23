package com.collectionsexample.practice.Service;

import com.collectionsexample.practice.Entities.HtmlContent;
import com.collectionsexample.practice.Entities.Otp;
import com.collectionsexample.practice.Entities.User;
import com.collectionsexample.practice.Repository.OtpRepository;
import com.collectionsexample.practice.Repository.UserRepository;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.awt.*;
import java.util.HashMap;
import java.util.Random;

@Slf4j
@Service
@RequiredArgsConstructor
public class EmailService {

    private JavaMailSender mailSender;
    private final UserRepository userRepository;
    private final OtpRepository otpRepository;
    private final HtmlContent htmlContent;


//    private  final HashMap<String,String> otpStorage=new HashMap<>();

    public Otp generateOtp(){
          String otp= String.valueOf(100000+new Random().nextInt(900000));
          long expirationTime=System.currentTimeMillis()+(5*60*1000);
        Otp otpObj=new Otp();
        otpObj.setOtp(otp);
        otpObj.setExpirationTime(expirationTime);
        return otpObj;
    }
    public String sentOtp(String email) throws MessagingException {

        User user=userRepository.findByEmail(email);
        if(user==null){
            log.info("user is not present");
            throw new RuntimeException("user is not found for the email : "+email);
        }
        Otp otp=generateOtp();
        otp.setEmail(email);
        otpRepository.save(otp);
//        SimpleMailMessage message=new SimpleMailMessage();
//        message.setTo(email);
//        message.setText("your otp is "+otp.getOtp());
//        message.setSubject("your otp ");
try {
    MimeMessage message = mailSender.createMimeMessage();
    MimeMessageHelper helper = new MimeMessageHelper(message, true);
    helper.setTo(email);
    helper.setSubject("Your otp verification code");
    helper.setText(htmlContent.data(otp.getOtp()), true);
    mailSender.send(message);
//        mailSender.send(message);
    return "otp sent successfully to the email " + email;
} catch (MessagingException e) {
    log.error("Email error: {}", e.getMessage());
    throw new RuntimeException("Failed to send OTP");
}

    }

    public String verifyOtp(String email,String otp){
        log.info("entered into verify otp in email service");
        Otp otpRes=otpRepository.findByEmail(email);
        if(otpRes==null){
            log.info("otp is expired or not generated");
            throw new RuntimeException("otp is expired or not generated");
        }

        if(otpRes.getExpirationTime()<System.currentTimeMillis()){
            log.info("otp is expired");
            otpRepository.delete(otpRes);
            throw new RuntimeException( "otp is expired");
        }
        if((otpRes.getOtp()).equals(otp)){
            log.info("otp is verified");
            otpRepository.delete(otpRes);
            return "otp is verified successfully";
        }
        throw new RuntimeException("wrong otp");
    }

    @Transactional
    @Scheduled(fixedRate = 60000)
   public void expireOtp(){
        log.info("removing expired otp's from db");
long currentTime= System.currentTimeMillis();
otpRepository.deleteByExpirationTimeLessThan(currentTime);
    }

}
