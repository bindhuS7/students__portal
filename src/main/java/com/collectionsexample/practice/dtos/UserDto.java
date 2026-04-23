package com.collectionsexample.practice.dtos;

import com.collectionsexample.practice.Enums.UserType;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
public class UserDto {
    private UUID user_id;
    private String user_name;
    private String password;
    private String email;
    private String phone_no;
    @Pattern(regexp = "STUDENT|STAFF", message = "Status must be STUDENT or STAFF")
    private UserType type_of_user;
    private LocalDateTime created_date_time;
}
