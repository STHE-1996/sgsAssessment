package com.sgsAssessement.sgsAssessment.services.serviceimpl;

import com.sgsAssessement.sgsAssessment.enums.HttpStatusEnum;
import com.sgsAssessement.sgsAssessment.exception.CustomeException;
import com.sgsAssessement.sgsAssessment.model.User;
import com.sgsAssessement.sgsAssessment.repository.UserRepository;
import com.sgsAssessement.sgsAssessment.request.LoginRequest;
import com.sgsAssessement.sgsAssessment.request.RegistrationRequest;
import com.sgsAssessement.sgsAssessment.security.JwtUtil;
import com.sgsAssessement.sgsAssessment.security.PasswordUtil;
import com.sgsAssessement.sgsAssessment.services.CommonService;
import com.sgsAssessement.sgsAssessment.services.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Slf4j
@Service
public class UserImplementation implements UserService {

    @Autowired
    public UserRepository userRepository;

    @Autowired
    public CommonService commonService;

    @Autowired
    public PasswordUtil  passwordUtil;

    @Override
    public User RegisterUser(RegistrationRequest request) throws IOException {
        Optional<User> user = Optional.ofNullable(userRepository.findByEmail(request.getEmail()));
        if (user.isPresent()) {
            throw new RuntimeException("User with this email already exists");
        }
        User userModel = new User();
        userModel.setEmail(request.getEmail());
        userModel.setUsername(request.getUsername());
        userModel.setRole(request.getRole());
        commonService.passwordMatchesConfirmation(request.getPasswordHash(), request.getPasswordHashConfirmPassword());
         passwordUtil.encode(request.getPasswordHash());
        userModel.setPasswordHash(request.getPasswordHash());

        String pin = String.valueOf(34555);
        userModel.setPin(pin);

        commonService.sendingEmailForForgotPassword(request.getEmail(), request.getUsername(), pin);
        return userRepository.save(userModel);
    }

    @Override
    public List<User> users(){
        return userRepository.findAll();
    }


    @Override
    public Optional<Map<String, String>> login(LoginRequest request) {
        Optional<User> userModel = Optional.ofNullable(userRepository.findByEmail(request.getEmail()));

        if (userModel.isPresent()) {
            if (request.getPassword().equals(userModel.get().getPasswordHash())) {
                JwtUtil jwtUtil = new JwtUtil();
                String token = jwtUtil.generateToken(userModel.get().getId());
                String role = String.valueOf(userModel.get().getRole());

                Map<String, String> response = new HashMap<>();
                response.put("token", token);
                response.put("role", role);
                return Optional.of(response);
            } else {
                throw new RuntimeException("Password is incorrect");
            }
        }
        return Optional.empty();
    }


    @Override
    public Optional<User> User(String userId){
        Optional<User> userModel = userRepository.findById(userId);
        if (userModel.isPresent()){
            return userModel;
        }
        return userModel;
    }

    @Override
    public ForgotPasswordResponse forgotPassword(String email) throws IOException {
        // Find user by email
        User userModel = userRepository.findByEmail(email);
        if (userModel != null) {
            String pin = String.valueOf(56765);

            // Send an email to the user with the PIN
//            commonService.sendingEmailForForgotPassword(userModel.getEmail(), userModel.getUsername(), pin);

            userModel.setPin(pin);

            userRepository.save(userModel);
            // Return a successful response
            return new ForgotPasswordResponse("The reset link has been sent to your email.");
        } else {
            // If the user is not found, throw an exception with a meaningful message
            throw new RuntimeException("No account found with the provided email address.");
        }
    }

    public class ForgotPasswordResponse {
        private String message;

        public ForgotPasswordResponse(String message) {
            this.message = message;
        }

        public String getMessage() {
            return message;
        }
    }



    @Override
    public ResponseEntity<?> verifyAccountMethod(String enteredPin) {
        Optional<User> userModelOptional = userRepository.findByPin(enteredPin);

        if (userModelOptional.isPresent()) {
            User userModel = userModelOptional.get();

            if (userModel.getVerificationStatus().equals(true)) {
                // This block will execute if the account is already verified
//                log.warn("Verification failed: Account already verified");
                throw new CustomeException().setDeveloperMessage(HttpStatusEnum.EMAIL_INVALID.getDeveloperMessage())
                        .setResponseCode(500)
                        .setResponseMessage("The account is already verified. Please log in.")
                        .setStatusCode(HttpStatus.NOT_FOUND);
            } else {
                // This block will execute if the account is not verified
//                log.info("Verification successful for user: {}", userModel.getUsername());

                // Update verification status
                userModel.setVerificationStatus("true");

                // Save the updated UserModel to the database
                userRepository.save(userModel);

                return ResponseEntity.ok("Verification successful. Welcome to ZionApp");
            }
        } else {

            throw new CustomeException().setDeveloperMessage(HttpStatusEnum.EMAIL_INVALID.getDeveloperMessage())
                    .setResponseCode(500)
                    .setResponseMessage("The account you are trying to verify does not exist")
                    .setStatusCode(HttpStatus.NOT_FOUND);
        }
    }


    @Override
    public String updatePassword(String email, String ptpPin, String newPassword, String confirmNewPassword) {
        boolean emailValidation = commonService.isValidEmail(email);
        Optional<User> userModelOptional = Optional.ofNullable(userRepository.findByEmail(email));
        if (userModelOptional.isPresent()) {
            User userModel1 = userModelOptional.get();
            if (userModel1.getPin().equals(ptpPin)) {
                commonService.isValidPassword(newPassword);
                if (commonService.passwordMatchesConfirmation(newPassword, confirmNewPassword)) {
                    userModel1.setPasswordHash(newPassword);
                    userRepository.save(userModel1);
                } else {
                    throw new CustomeException().setDeveloperMessage(HttpStatusEnum.PASSWORD_DO_NOT_MATCH.getDeveloperMessage())
                            .setResponseCode(500)
                            .setResponseMessage(commonService.getMessage(HttpStatusEnum.PASSWORD_DO_NOT_MATCH.getKey()))
                            .setStatusCode(HttpStatus.NOT_FOUND);

                }
            } else {

                throw new RuntimeException("The account does not exist");
//                throw new CustomeException().setDeveloperMessage(HttpStatusEnum.ACCOUNT_NOT_EXIST.getDeveloperMessage())
//                        .setResponseCode(500)
//                        .setResponseMessage(commonService.getMessage(HttpStatusEnum.ACCOUNT_NOT_EXIST.getKey()))
//                        .setStatusCode(HttpStatus.NOT_FOUND);
            }
        } else {
            throw new CustomeException().setDeveloperMessage(HttpStatusEnum.PIN_INCORRECT.getDeveloperMessage())
                    .setResponseCode(500)
                    .setResponseMessage(commonService.getMessage(HttpStatusEnum.PIN_INCORRECT.getKey()))
                    .setStatusCode(HttpStatus.NOT_FOUND);
        }
        return "You have successfully generated the new password, click the button to login";
    }
}
