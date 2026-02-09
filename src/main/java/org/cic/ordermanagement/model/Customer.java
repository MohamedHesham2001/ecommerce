package org.cic.ordermanagement.model;

import jakarta.persistence.*;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.springframework.boot.context.properties.bind.DefaultValue;

import java.time.Instant;

@Entity
@Table(name = "customer", schema = "order_management_system")
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Integer id;

    @Column(name = "email", nullable = false, length = 300)
    private String email;

    @Column(name = "password", nullable = false, length = 1000)
    private String password;

    @Column(name = "first_name", nullable = false, length = 50)
    private String firstName;

    @Column(name = "last_name", nullable = false, length = 50)
    private String lastName;

    @Column(name = "phone", nullable = false, unique = true, length = 20)
    private String phone;

    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "created_at")
    @CreationTimestamp
    private Instant createdAt;

    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "updated_at")
    @UpdateTimestamp
    private Instant updatedAt;

    @ColumnDefault("1")
    @Column(name = "is_active")
    private Boolean isActive = true;

    // ✅ NEW: OTP fields for registration
    @Column(name = "otp", length = 4)
    private String otp;

    @Column(name = "otp_sent_at")
    private Instant otpSentAt;

    @Column(name = "otp_verified_at")
    private Instant otpVerifiedAt;

    @Column(name = "is_verified")
    private Boolean isVerified = false;  // Default: not verified

    // ✅ NEW: OTP fields for password reset
    @Column(name = "reset_pass_otp", length = 4)
    private String resetPassOtp;

    @Column(name = "reset_pass_otp_sent_at")
    private Instant resetPassOtpSentAt;

    @Column(name = "reset_pass_otp_verified_at")
    private Instant resetPassOtpVerifiedAt;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Instant updatedAt) {
        this.updatedAt = updatedAt;
    }

    public Boolean getIsActive() {
        return isActive;
    }

    public void setIsActive(Boolean isActive) {
        this.isActive = isActive;
    }

    public Boolean getActive() {
        return isActive;
    }

    public void setActive(Boolean active) {
        isActive = active;
    }

    public String getOtp() {
        return otp;
    }

    public void setOtp(String otp) {
        this.otp = otp;
    }

    public Instant getOtpSentAt() {
        return otpSentAt;
    }

    public void setOtpSentAt(Instant otpSentAt) {
        this.otpSentAt = otpSentAt;
    }

    public Instant getOtpVerifiedAt() {
        return otpVerifiedAt;
    }

    public void setOtpVerifiedAt(Instant otpVerifiedAt) {
        this.otpVerifiedAt = otpVerifiedAt;
    }

    public Boolean getVerified() {
        return isVerified;
    }

    public void setVerified(Boolean verified) {
        isVerified = verified;
    }

    public String getResetPassOtp() {
        return resetPassOtp;
    }

    public void setResetPassOtp(String resetPassOtp) {
        this.resetPassOtp = resetPassOtp;
    }

    public Instant getResetPassOtpSentAt() {
        return resetPassOtpSentAt;
    }

    public void setResetPassOtpSentAt(Instant resetPassOtpSentAt) {
        this.resetPassOtpSentAt = resetPassOtpSentAt;
    }

    public Instant getResetPassOtpVerifiedAt() {
        return resetPassOtpVerifiedAt;
    }

    public void setResetPassOtpVerifiedAt(Instant resetPassOtpVerifiedAt) {
        this.resetPassOtpVerifiedAt = resetPassOtpVerifiedAt;
    }
}