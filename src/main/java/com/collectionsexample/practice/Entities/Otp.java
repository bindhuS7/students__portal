package com.collectionsexample.practice.Entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Otp {
    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private String email;
    private String otp;
    private long expirationTime;

}
