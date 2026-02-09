package org.cic.ordermanagement.api.controller.auth;

import jakarta.validation.Valid;
import org.cic.ordermanagement.api.DTO.request.customer.*;
import org.cic.ordermanagement.api.DTO.response.ApiResponse;
import org.cic.ordermanagement.api.DTO.response.customer.ProfileDTO;
import org.cic.ordermanagement.service.CustomerService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping ("api/auth")
public class AuthenticationController {

    private final CustomerService service;

    public AuthenticationController(CustomerService customerService) {
        this.service = customerService;
    }

    @PostMapping("/register")
    public ResponseEntity<ApiResponse> registerCustomer(@RequestBody @Valid RegistrationDTO registrationDTO) {
        ProfileDTO registrationResponseDTO = service.registerCustomer(registrationDTO);
        return
                ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(
                "OTP has been sent to " + registrationResponseDTO.getEmail() + " Please verify the OTP to complete the registration",
                registrationResponseDTO));
    }

    @PostMapping("/verifyOtp")
    public ResponseEntity<ApiResponse> verifyOtp(@RequestBody @Valid VerifyOtpDTO verifyOtpDTO) {
        service.verifyOtp(verifyOtpDTO);
        return ResponseEntity.status(HttpStatus.OK).body(ApiResponse.success("OTP Verified Successfully", null));
    }

    @PostMapping("/resendOtp")
    public ResponseEntity<ApiResponse> resendOtp (@RequestBody @Valid SendOtpDTO resendOtpDTO) {
        service.resendOtp(resendOtpDTO);
        return ResponseEntity.status(HttpStatus.OK).body(ApiResponse.success("OTP sent Successfully to : " + resendOtpDTO.getEmail(), null));
    }

    @PostMapping("/resetPassword/sendOtp")
    public ResponseEntity<ApiResponse> resetPasswordSendOtp (@RequestBody @Valid SendOtpDTO resetPasswordSendOtpDTO){
        service.resetPasswordSendOtp(resetPasswordSendOtpDTO);
        return ResponseEntity.status(HttpStatus.OK).body(ApiResponse.success("OTP sent Successfully to : " + resetPasswordSendOtpDTO.getEmail(), null));
    }

    @PostMapping("/resetPassword/verifyOtp")
    public ResponseEntity<ApiResponse> verifyResetPassOtp (@RequestBody @Valid VerifyOtpDTO resetPasswordVerifyOtpDTO){
        service.verifyResetPassOtp(resetPasswordVerifyOtpDTO);
        return ResponseEntity.status(HttpStatus.OK).body(ApiResponse.success("OTP Verified Successfully", null));
    }

    @PostMapping("/resetPassword/setPassword")
    public ResponseEntity<ApiResponse> setNewPassword (@RequestBody @Valid SetNewPasswordDTO setNewPasswordDTO) {
        service.setNewPassword(setNewPasswordDTO);
        return ResponseEntity.status(HttpStatus.OK).body(ApiResponse.success("Password Reset Successfully", null));
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse> login (@RequestBody @Valid LoginDTO loginDTO){
        ProfileDTO response = service.login(loginDTO);
        return ResponseEntity.ok()
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + response.getToken())
                .body(ApiResponse.success("Login Successful", response));
    }

}
