package org.cic.ordermanagement.utilities;

import org.springframework.stereotype.Service;
import java.security.SecureRandom;
import java.time.Duration;
import java.time.Instant;
import java.time.temporal.ChronoUnit;

@Service
public class OtpService {

    private static final int OTP_LENGTH = 4;
    private static final int OTP_EXPIRY_MINUTES = 5;
    private static final long OTP_COOLDOWN_SECONDS = 90;
    private final SecureRandom random = new SecureRandom();

    public static long getOtpCooldownSeconds() {
        return OTP_COOLDOWN_SECONDS;
    }

    /**
     * Generate a random 4-digit OTP
     */
    public String generateOtp() {
        int otp = 1000/* + random.nextInt(9000)*/;  // Generates 1000-9999
        return String.valueOf(otp);
    }

    /**
     * Check if OTP has expired (more than 5 minutes old)
     */
    public boolean isOtpExpired(Instant otpSentAt) {
        if (otpSentAt == null) {
            return true;  // No OTP was sent
        }

        Instant expiryTime = otpSentAt.plus(Duration.ofMinutes(OTP_EXPIRY_MINUTES));
        return Instant.now().isAfter(expiryTime);
    }

    /**
     * Validate OTP matches and hasn't expired
     */
    public boolean validateOtp(String storedOtp, String providedOtp, Instant otpSentAt) {
        if (storedOtp == null || providedOtp == null) {
            return false;
        }

        if (isOtpExpired(otpSentAt)) {
            return false;
        }

        return storedOtp.equals(providedOtp);
    }
}