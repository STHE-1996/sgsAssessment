package com.sgsAssessement.sgsAssessment.services;

import com.sgsAssessement.sgsAssessment.model.User;
import com.sgsAssessement.sgsAssessment.request.LoginRequest;
import com.sgsAssessement.sgsAssessment.request.RegistrationRequest;
import com.sgsAssessement.sgsAssessment.services.serviceimpl.UserImplementation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public interface UserService {
    @Autowired
//    private PasswordUtil passwordUtil;
    User RegisterUser(RegistrationRequest request) throws IOException;

    List<User> users();

    Optional<Map<String, String>> login(LoginRequest request);

    Optional<User> User(String userId);

    UserImplementation.ForgotPasswordResponse forgotPassword(String email) throws IOException;

    ResponseEntity<?> verifyAccountMethod(String enteredPin);

    String updatePassword(String email, String ptpPin, String newPassword, String confirmNewPassword);
}
