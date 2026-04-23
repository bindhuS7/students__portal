package com.collectionsexample.practice.Repository;

import com.collectionsexample.practice.Entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {

    @Query(value = "SELECT * FROM user_logins WHERE email= :email",nativeQuery = true)
    User findByEmail(String email);

    @Query(value = "SELECT * FROM user_logins WHERE phone_no= :phoneNo",nativeQuery = true)
    User findByPhoneNo(String phoneNo);
}
