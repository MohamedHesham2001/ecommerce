package org.cic.ordermanagement.api.controller.customer;

import jakarta.validation.Valid;
import org.cic.ordermanagement.api.DTO.request.customer.EditProfileDTO;
import org.cic.ordermanagement.api.DTO.response.ApiResponse;
import org.cic.ordermanagement.api.DTO.response.customer.ProfileDTO;
import org.cic.ordermanagement.service.CustomerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/customer")
public class CustomerController {
    private final CustomerService service;

    public CustomerController(CustomerService service) {
        this.service = service;
    }

    @GetMapping("/profile")
    public ResponseEntity<ApiResponse> getProfilegetProfile(@AuthenticationPrincipal String email)
    {
        ProfileDTO profileDTO = service.getProfile(email);
        return ResponseEntity.status(HttpStatus.OK).body(ApiResponse.success("Profile fetched Successfully", profileDTO));
    }

    @PutMapping("/profile")
    public ResponseEntity<ApiResponse> editProfile
            (@RequestBody @Valid EditProfileDTO editProfileDTO,
             @AuthenticationPrincipal String email){
        ProfileDTO editedProfileDTO = service.editProfile(email, editProfileDTO);
        return ResponseEntity.status(HttpStatus.OK).body(ApiResponse.success("Profile Saved Successfully", editedProfileDTO));
    }
}
