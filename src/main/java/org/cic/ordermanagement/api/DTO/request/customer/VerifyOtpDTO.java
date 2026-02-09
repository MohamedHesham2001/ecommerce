package org.cic.ordermanagement.api.DTO.request.customer;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class VerifyOtpDTO {
    @NotBlank(message = "OTP is Required")
    @NotNull(message = "OTP is Required")
    private String otp;

    @NotBlank(message = "Email is Required")
    @NotNull(message = "Email is Required")
    private String email;

    public String getOtp() {
        return otp;
    }

    public void setOtp(String otp) {
        this.otp = otp;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
