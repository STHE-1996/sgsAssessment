package com.sgsAssessement.sgsAssessment.controller;

import com.sgsAssessement.sgsAssessment.enums.HttpStatusEnum;
import com.sgsAssessement.sgsAssessment.model.User;
import com.sgsAssessement.sgsAssessment.request.ForgotPasswordRequest;
import com.sgsAssessement.sgsAssessment.request.LoginRequest;
import com.sgsAssessement.sgsAssessment.request.RegistrationRequest;
import com.sgsAssessement.sgsAssessment.request.UpdatePasswordRequest;
import com.sgsAssessement.sgsAssessment.response.GenericResponse;
import com.sgsAssessement.sgsAssessment.response.LoginResponse;
import com.sgsAssessement.sgsAssessment.services.UserService;
import com.sgsAssessement.sgsAssessment.services.serviceimpl.UserImplementation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
@RestController
@RequestMapping("/api")
public class UserController {

    @Autowired
    private UserService userservice;

    @PostMapping("/RegisterUser")
    public ResponseEntity<GenericResponse> RegisterUser(@RequestBody RegistrationRequest request) throws IOException {
        User userModel= userservice.RegisterUser(request);
        return ResponseEntity.ok(new GenericResponse()
                .setResponseCode(HttpStatusEnum.SUCCESSFUL.getCode())
                .setDeveloperMessage(HttpStatusEnum.SUCCESSFUL.getDeveloperMessage())
                .setResponseMessage("Successfully Registered in")
                .setData(String.valueOf(userModel.getId())));
    }

    @GetMapping("/AllUsers")
    public List<User> AllUsers(){
        return userservice.users();
    }

//    @PostMapping("/login")
//    public Optional<UserModel> login(@RequestBody LoginRequest request){
//        return userservice.login(request);
//    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request) {
        Optional<Map<String, String>> loginResult = userservice.login(request);

        if (loginResult.isPresent()) {
            Map<String, String> result = loginResult.get();
            String token = result.get("token");
            String role = result.get("role");

            LoginResponse response = new LoginResponse();
            response.setResponseCode(HttpStatusEnum.SUCCESSFUL.getCode());
            response.setDeveloperMessage(HttpStatusEnum.SUCCESSFUL.getDeveloperMessage());
            response.setResponseMessage("Successfully Logged in");
            response.setData(token);
            response.setRole(role);

            return ResponseEntity.ok(response);

        } else {
            LoginResponse response = new LoginResponse();
            response.setResponseCode(HttpStatusEnum.UNAUTHORIZED.getCode());
            response.setDeveloperMessage(HttpStatusEnum.UNAUTHORIZED.getDeveloperMessage());
            response.setResponseMessage("Login failed");

            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
        }
    }


    @PostMapping("/VerifyAccount")
    public ResponseEntity<?> verifyAccount(@RequestBody Map<String, String> requestBody) {
        String enteredPin = requestBody.get("enteredPin");
        System.out.println("Received PIN: " + enteredPin);

        try {
            String verificationMessage = String.valueOf(userservice.verifyAccountMethod(enteredPin));
            return ResponseEntity.ok(verificationMessage);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(createErrorResponse("The account you are trying to verify does not exist"));
        }
    }



    @GetMapping("/User/{userId}")
    public Optional<User> User(@PathVariable String userId) {
        return userservice.User(userId);
    }

    private Map<String, String> createErrorResponse(String errorMessage) {
        Map<String, String> errorResponse = new HashMap<>();
        errorResponse.put("message", errorMessage);
        return errorResponse;
    }


    @PostMapping("/ForgotPassword")
    public ResponseEntity<?> ForgotPassword(@RequestBody ForgotPasswordRequest request) throws IOException {
        UserImplementation.ForgotPasswordResponse response = userservice.forgotPassword(request.getEmail());

        return ResponseEntity.ok(new GenericResponse()
                .setResponseCode(HttpStatusEnum.SUCCESSFUL.getCode())
                .setDeveloperMessage(HttpStatusEnum.SUCCESSFUL.getDeveloperMessage())
                .setResponseMessage(response.getMessage()));
    }

    @PostMapping("/UpdatePassword")
    public ResponseEntity<?> UpdatePassword(@RequestBody UpdatePasswordRequest request) {
        return new ResponseEntity<>(userservice.updatePassword(request.getEmail(), request.getOtpPin(), request.getNewPassword(), request.getConfirmNewPassword()), HttpStatus.OK);
    }

}
