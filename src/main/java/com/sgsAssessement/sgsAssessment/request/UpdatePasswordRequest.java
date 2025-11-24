package com.sgsAssessement.sgsAssessment.request;

import lombok.Data;


@Data
public class UpdatePasswordRequest {
    private String email;
    private String otpPin;
    private String newPassword;
    private String confirmNewPassword;

    public String getEmail() { return email; }
    public String getOtpPin() { return otpPin; }
    public String getNewPassword() { return newPassword; }
    public String getConfirmNewPassword() { return confirmNewPassword; }

}
