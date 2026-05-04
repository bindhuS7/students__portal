package com.collectionsexample.practice.dtos;

import com.collectionsexample.practice.Enums.UserType;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
public class LoggedInDto {
    private UUID user_id;
    private String user_name;
    private String email;
    private String jwtToken;
}
