package com.collectionsexample.practice.Service;


import com.collectionsexample.practice.Entities.User;
//import com.collectionsexample.practice.Repository.userRepository;
import com.collectionsexample.practice.Enums.UserType;
import com.collectionsexample.practice.configuration.JwtService;
import org.springframework.security.authentication.AuthenticationManager;

import com.collectionsexample.practice.Repository.UserRepository;
import com.collectionsexample.practice.dtos.LoggedInDto;
import com.collectionsexample.practice.dtos.UserDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@Slf4j
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final AuthenticationManager authenticationManager;

    private final JwtService jwtConfig;
    public UserDto register(UserDto dto) {
        log.info("entered into register () of user service" + dto);
        User user = mapToUser(dto);
        User userRes = userRepository.save(user);
        return mapToUserDto(userRes);
    }
    public User mapToUser(UserDto dto) {
        User user = new User();
        BeanUtils.copyProperties(dto, user);
        user.setCreated_date_time(LocalDateTime.now());
        user.setType_of_user(dto.getType_of_user());
        return user;
    }
    public UserDto mapToUserDto(User user) {
        UserDto dto = new UserDto();
        BeanUtils.copyProperties(user, dto);
        dto.setUser_id(user.getUser_id());
        dto.setType_of_user(user.getType_of_user());
        return dto;
    }
    public List<UserDto> getAll() {
        log.info("entered into getAll () of user service");
        List<User> userList = userRepository.findAll();
        return userList.stream().map(this::mapToUserDto).toList();
    }

    public UserDto update(UserDto dto) {
        log.info("entered into update () of user service");
        Optional<User> user = userRepository.findById(dto.getUser_id());
        if (user.isEmpty()) {
            log.info("user not present to update it");
           throw new RuntimeException( "user not present to update it");
        }
        log.info("user present to update it");
        if(dto.getEmail()!=null && dto.getEmail().isEmpty()&& dto.getEmail().equals(user.get().getEmail())){
           log.info("email values is set ,value is "+dto.getEmail());
            user.get().setEmail(dto.getEmail());
        }
        if(dto.getUser_name()!=null && !dto.getUser_name().isEmpty()&& !dto.getUser_name().equals(user.get().getUser_name())){
            log.info("user name values is set ,value is "+dto.getUser_name());
            user.get().setUser_name(dto.getUser_name());
        }
        if(dto.getPhone_no()!=null && !dto.getPhone_no().isEmpty()&& !dto.getPhone_no().equals(user.get().getPhone_no())){
            log.info("Phone no. values is set ,value is "+dto.getPhone_no());
            user.get().setPhone_no(dto.getPhone_no());
        }
             User userRes=userRepository.save(user.get());

        return mapToUserDto(userRes);
    }


    public UserDto getById(UUID userId) {
        log.info("entered into update () of user service");
  Optional<User> user=userRepository.findById(userId);
  if(user.isEmpty()){
      log.info("user not found for the user id "+userId);
      throw new RuntimeException("user not found for the user id "+userId);
  }
  return mapToUserDto(user.get());

    }

    public LoggedInDto login(String email, String password) {
        log.info("entered into login () of user service");
        User user=userRepository.findByEmail(email);

        if(user==null){
            log.info("user not found for the email "+email);
            throw new RuntimeException("user not found for the email "+email);
        }

        //this inbuilt method validate user by considering details from DB
        //validate user and email verification also done
//        authenticationManager.authenticate(
//                new UsernamePasswordAuthenticationToken(email,password)
//        );
        String token=jwtConfig.generateToken(email);


//        if(user.getPassword().equals(password)){
            log.info("user present for email and password is verified "+email+" , pwd: "+password);
            LoggedInDto dto=new LoggedInDto();
             BeanUtils.copyProperties(user,dto);
             dto.setJwtToken(token);
            return dto;
//        }
//        log.info("wrong password try with correct password");
//        throw  new RuntimeException("wrong password try with correct password");
    }

       public UserDto phonePasswordLogin(String phoneNo, String password) {
        log.info("entered into phonePasswordLogin () of user service");
        User user=userRepository.findByPhoneNo(phoneNo);

        if(user==null){
            log.info("user not found for the phone no "+phoneNo);
            throw new RuntimeException("user not found for the phone no "+phoneNo);
        }
        if(user.getPassword().equals(password)){
            log.info("user present for phone no and password is verified "+phoneNo+" , pwd: "+password);
            return mapToUserDto(user);
        }
        log.info("wrong password try with correct password");
        throw  new RuntimeException("wrong password try with correct password");
    }

    public String setPassword(String phoneNo, String password) {
        log.info("entered into setPassword () of user service");
        User user=userRepository.findByPhoneNo(phoneNo);

        if(user==null){
            log.info("user not found for the phone no "+phoneNo);
            throw new RuntimeException("user not found for the phone no "+phoneNo);
        }
        user.setPassword(password);
       userRepository.save(user);
            return "password is updated";

    }
}