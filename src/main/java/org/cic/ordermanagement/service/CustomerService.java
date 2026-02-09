package org.cic.ordermanagement.service;

import org.cic.ordermanagement.api.DTO.request.customer.*;
import org.cic.ordermanagement.api.DTO.response.customer.ProfileDTO;
import org.cic.ordermanagement.exception.ValidationExceptions;
import org.cic.ordermanagement.model.entity.Customer;
import org.cic.ordermanagement.model.repository.CustomerRepository;
import org.cic.ordermanagement.utilities.EmailService;
import org.cic.ordermanagement.utilities.JwtService;
import org.cic.ordermanagement.utilities.OtpService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Duration;
import java.time.Instant;

import static org.cic.ordermanagement.utilities.OtpService.getOtpCooldownSeconds;

@Service
public class CustomerService {
    private final OtpService otpService;
    private final EmailService emailService;
    private CustomerRepository customerRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    public CustomerService (CustomerRepository customerRepository, PasswordEncoder passwordEncoder, OtpService otpService, EmailService emailService, JwtService jwtService)
    {
        this.customerRepository = customerRepository;
        this.passwordEncoder = passwordEncoder;
        this.otpService = otpService;
        this.emailService = emailService;
        this.jwtService = jwtService;
    }


    @Transactional
    public ProfileDTO registerCustomer(RegistrationDTO registrationDTO){
        if(customerRepository.findByEmailIgnoreCase(registrationDTO.getEmail()).isPresent())
        {
            throw new ValidationExceptions("Email Address Already Exists");
        }
        if(customerRepository.findByPhone(registrationDTO.getPhone()).isPresent())
        {
            throw new ValidationExceptions("Phone Number Already Exists");
        }
        Customer customer = new Customer();
        customer.setEmail(registrationDTO.getEmail());
        customer.setFirstName(registrationDTO.getFirstName());
        customer.setLastName(registrationDTO.getLastName());
        customer.setPhone(registrationDTO.getPhone());
        customer.setPassword(passwordEncoder.encode(registrationDTO.getPassword()));
        customer.setOtp(otpService.generateOtp());
        customer.setOtpSentAt(Instant.now());
        Customer savedCustomer = customerRepository.save(customer);
        emailService.sendOtpEmail(savedCustomer.getEmail(), savedCustomer.getOtp(), (savedCustomer.getFirstName() + " " + savedCustomer.getLastName()));
        ProfileDTO registrationResponseDTO = new ProfileDTO(savedCustomer);
        return registrationResponseDTO;
    }

    @Transactional
    public void verifyOtp (VerifyOtpDTO verifyOtpDTO) {
        if (!(customerRepository.findByEmailIgnoreCase(verifyOtpDTO.getEmail()).isPresent()))
        {
            throw new ValidationExceptions("Email Address Doesn't exist");
        }
        Customer customer = customerRepository.findByEmail(verifyOtpDTO.getEmail());
        if (otpService.isOtpExpired(customer.getOtpSentAt()))
        {
            throw new ValidationExceptions("OTP expired, please request a new one");
        }
        if ((otpService.validateOtp(customer.getOtp(), verifyOtpDTO.getOtp(), customer.getOtpSentAt()) == false))
        {
            throw new ValidationExceptions("Invalid OTP");
        }
        customer.setVerified(true);
        customer.setOtpVerifiedAt(Instant.now());
        customer.setOtp(null);
        customer.setOtpSentAt(null);
        customerRepository.save(customer);
    }

    @Transactional
    public void resendOtp (SendOtpDTO resendOtpDTO) {
        if (!(customerRepository.findByEmailIgnoreCase(resendOtpDTO.getEmail()).isPresent())){
            throw new ValidationExceptions("Email Address Doesn't Exist");
        }
        Customer customer = customerRepository.findByEmail(resendOtpDTO.getEmail());
        if (customer.getOtpSentAt()!= null) {
            // ha3mel variable asheel feh a2rab valid instant yenfa3 yetb3et otp feha
            Instant nextAllowedTime = customer.getOtpSentAt().plusSeconds(getOtpCooldownSeconds());
            if (Instant.now().isBefore(nextAllowedTime)) {
                long remainingSeconds = Duration.between(Instant.now(), nextAllowedTime).getSeconds();
                throw new ValidationExceptions("Please Wait " + remainingSeconds + " Seconds before requesting a new OTP");
            }
        }
        customer.setOtpVerifiedAt(null);
        customer.setOtp(otpService.generateOtp());
        emailService.sendOtpEmail(customer.getEmail(), customer.getOtp(), customer.getFirstName());
        customer.setOtpSentAt(Instant.now());
        customerRepository.save(customer);
    }

    public void resetPasswordSendOtp (SendOtpDTO resetPasswordSendOtpDTO) {
        if (!(customerRepository.findByEmailIgnoreCase(resetPasswordSendOtpDTO.getEmail()).isPresent())){
            throw new ValidationExceptions("Email Address Doesn't Exist");
        }
        Customer customer = customerRepository.findByEmail(resetPasswordSendOtpDTO.getEmail());
        if (customer.getResetPassOtpSentAt()!= null) {
            // ha3mel variable asheel feh a2rab valid instant yenfa3 yetb3et otp feha
            Instant nextAllowedTime = customer.getResetPassOtpSentAt().plusSeconds(getOtpCooldownSeconds());
            if (Instant.now().isBefore(nextAllowedTime)) {
                long remainingSeconds = Duration.between(Instant.now(), nextAllowedTime).getSeconds();
                throw new ValidationExceptions("Please Wait " + remainingSeconds + " Seconds before requesting a new OTP");
            }
        }
        customer.setResetPassOtpVerifiedAt(null);
        customer.setResetPassOtp(otpService.generateOtp());
        emailService.sendPasswordResetOtpEmail(customer.getEmail(), customer.getResetPassOtp(), customer.getFirstName());
        customer.setResetPassOtpSentAt(Instant.now());
        customerRepository.save(customer);
    }

    @Transactional
    public void verifyResetPassOtp(VerifyOtpDTO verifyOtpDTO) {

        Customer customer = customerRepository
                .findByEmailIgnoreCase(verifyOtpDTO.getEmail())
                .orElseThrow(() ->
                        new ValidationExceptions("Email Address Doesn't exist")
                );

        if (customer.getResetPassOtpSentAt() == null || customer.getResetPassOtp() == null) {
            throw new ValidationExceptions("No reset password OTP was requested");
        }

        if (otpService.isOtpExpired(customer.getResetPassOtpSentAt())) {
            throw new ValidationExceptions("OTP expired, please request a new one");
        }

        if (!otpService.validateOtp(
                customer.getResetPassOtp(),
                verifyOtpDTO.getOtp(),
                customer.getResetPassOtpSentAt())) {

            throw new ValidationExceptions("Invalid OTP");
        }

        customer.setResetPassOtpVerifiedAt(Instant.now());

        customer.setResetPassOtp(null);
        customer.setResetPassOtpSentAt(null);

        customerRepository.save(customer);
    }

    @Transactional
    public void setNewPassword (SetNewPasswordDTO setNewPasswordDTO){
        Customer customer = customerRepository
                .findByEmailIgnoreCase(setNewPasswordDTO.getEmail())
                .orElseThrow(() ->
                        new ValidationExceptions("Email Address Doesn't exist")
                );

        if(customer.getResetPassOtpVerifiedAt() == null){
            throw new ValidationExceptions("Please Verify Your OTP first");
        }

        Instant allowedPeriod = customer.getResetPassOtpVerifiedAt().plusSeconds(300);
        if (Instant.now().isAfter(allowedPeriod)){
            throw new ValidationExceptions("Please Request a new OTP to be able to Reset your Password");
        }

        customer.setPassword(passwordEncoder.encode(setNewPasswordDTO.getPassword()));
        customer.setResetPassOtpVerifiedAt(null);
        customerRepository.save(customer);
    }

    @Transactional
    public ProfileDTO login (LoginDTO loginDTO) {
        Customer customer = customerRepository
                .findByEmailIgnoreCase(loginDTO.getEmail())
                .orElseThrow(() ->
                        new ValidationExceptions("Invalid Email or Password")
                );
        if (!(passwordEncoder.matches(loginDTO.getPassword(), customer.getPassword()))) {
            throw new ValidationExceptions("Invalid Email or Password");
        }
        if (customer.getVerified() == false) {
            throw new ValidationExceptions("Account Not Verified, please verify your OTP in order to login");
        }
        String token = jwtService.generateToken(customer.getId(), customer.getEmail());
        ProfileDTO profileDTO = new ProfileDTO(customer.getId(), customer.getEmail(), customer.getFirstName(), customer.getLastName(), customer.getPhone(), token);
        return profileDTO;
    }

    @Transactional
    public ProfileDTO getProfile (String email) {
        Customer customer = customerRepository.findByEmailIgnoreCase(email).orElseThrow(() -> new ValidationExceptions("Customer Not found"));
        ProfileDTO profileDTO = new ProfileDTO(customer);
        return profileDTO;
    }
    @Transactional
    public ProfileDTO editProfile (String email, EditProfileDTO editProfileDTO){
        Customer customer = customerRepository.findByEmailIgnoreCase(email).orElseThrow(() -> new ValidationExceptions("Customer Not found"));
        if (customerRepository.findByEmailIgnoreCase(editProfileDTO.getEmail()).isPresent()){
            throw new ValidationExceptions("Email Already Exists");
        }
        if (customerRepository.findByPhone(editProfileDTO.getPhone()).isPresent()){
            throw new ValidationExceptions("Phone Number Already Exists");
        }
        customer.setEmail(editProfileDTO.getEmail());
        customer.setPhone(editProfileDTO.getPhone());
        customer.setFirstName(editProfileDTO.getFirstName());
        customer.setLastName(editProfileDTO.getLastName());
        Customer savedCustomer = customerRepository.save(customer);
        ProfileDTO profileDTO = new ProfileDTO(savedCustomer);
        return profileDTO;
    }
}


