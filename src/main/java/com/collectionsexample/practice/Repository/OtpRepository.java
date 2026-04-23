package com.collectionsexample.practice.Repository;

import com.collectionsexample.practice.Entities.Otp;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OtpRepository extends JpaRepository<Otp,Integer> {

    Otp findByEmail(String email);

    void deleteByExpirationTimeLessThan(long currentTime);
}
