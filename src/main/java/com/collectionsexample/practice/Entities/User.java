package com.collectionsexample.practice.Entities;

import com.collectionsexample.practice.Enums.UserType;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;


@Entity
@Table(name = "user_logins")
@Data
public class User {

    @Id
    @GeneratedValue
    @Column(updatable = false, nullable = false)
    private UUID user_id;
    private String user_name;
    private String password;
    @Column(unique = true)
    private String email;
    @Column(unique = true)
    private String phone_no;
    @Enumerated(EnumType.STRING)
    private UserType type_of_user;
    private LocalDateTime created_date_time;
}
