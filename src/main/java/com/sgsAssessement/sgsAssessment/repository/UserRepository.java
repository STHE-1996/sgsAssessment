package com.sgsAssessement.sgsAssessment.repository;

import com.sgsAssessement.sgsAssessment.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, String> {
    User findByEmail(String email);

    Optional<User> findByPin(String enteredPin);
}
