package com.event.otp_demo.repository;

import com.event.otp_demo.model.UserData;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface UserRepo extends MongoRepository<UserData, String> {
    Optional<UserData> findByEmail(String email);
}