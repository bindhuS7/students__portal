package com.collectionsexample.practice.Controller;


//import com.collectionsexample.practice.Service.EmailService;
//import com.collectionsexample.practice.Service.OtpService;
import com.collectionsexample.practice.Service.UserService;
import com.collectionsexample.practice.dtos.LoggedInDto;
import com.collectionsexample.practice.dtos.UserDto;
import jakarta.mail.MessagingException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/user")
@Slf4j
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;
//    private final OtpService otpService;
//    private final EmailService emailService;

   @PostMapping("/register")
    public UserDto register(@RequestBody UserDto dto){
    log.info("entered into register() of user controller");
     return userService.register( dto);
    }
     @GetMapping("/getAll")
     public List<UserDto> getAll(){
    log.info("entered into getAll() of user controller");
    return userService.getAll();
   }
    @GetMapping("/getById")
    public UserDto getById(@RequestParam UUID user_id){
        log.info("entered into getById() of user controller");
        return userService.getById( user_id);
    }
    @PutMapping("/update")
    public UserDto update(@RequestBody UserDto dto){
        log.info("entered into update() of user controller");
        return userService.update( dto);
    }
    @PostMapping("/email/login")
    public LoggedInDto login(@RequestParam String email, @RequestParam String password){
        log.info("entered into login() of user controller");
        return userService.login(email,password);
    }
//    @PostMapping("/phone/otp")
//    public String phoneLogin(@RequestParam String phone_no){
//        log.info("entered into phoneLogin() of user controller");
//        return otpService.sentOtp(phone_no);
//    }
//    @PostMapping("/verify/otp")
//    public String verifyOtp(@RequestParam String phone_no,@RequestParam String otp){
//        log.info("entered into verifyOtp() of user controller");
//        return otpService.verifyOtp(phone_no,otp);
//    }
    @PostMapping("/phone/login")
    public UserDto phonePasswordLogin(@RequestParam String phone_no,@RequestParam String password){
        log.info("entered into phonePasswordLogin() of user controller");
        return userService.phonePasswordLogin(phone_no,password);
    }
    @PutMapping("/set/password")
    public String setPassword(@RequestParam String phone_no,@RequestParam String password){
        log.info("entered into setPassword() of user controller");
        return userService.setPassword(phone_no,password);
    }
//    @PostMapping("/email/otp")
//    public String emailOtp(@RequestParam String email) throws MessagingException {
//        log.info("entered into emailOtp() of user controller");
//        return emailService.sentOtp(email);
//    }
//    @PostMapping("/email/verify/otp")
//    public String emailOtpVerification(@RequestParam String email,@RequestParam String otp){
//        log.info("entered into verifemailOtpVerificationyOtp() of user controller");
//        return emailService.verifyOtp(email,otp);
//    }
}

