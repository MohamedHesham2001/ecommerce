package org.cic.ordermanagement.utilities;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    private final JavaMailSender mailSender;

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }
    @Async
    public void sendOtpEmail(String toEmail, String otp, String customerName) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom("mohamedhesham0144@gmail.com");
        message.setTo(toEmail);
        message.setSubject("Your OTP for Account Verification");
        message.setText(
                "Hello " + customerName + ",\n\n" +
                        "Your OTP for account verification is: " + otp + "\n\n" +
                        "This OTP will expire in 5 minutes.\n\n" +
                        "If you didn't request this, please ignore this email.\n\n" +
                        "Best regards,\n" +
                        "Mohamed Zaher"
        );

        mailSender.send(message);
    }
    @Async
    public void sendPasswordResetOtpEmail(String toEmail, String otp, String customerName) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom("mohamedhesham0144@gmail.com");
        message.setTo(toEmail);
        message.setSubject("Password Reset OTP");
        message.setText(
                "Hello " + customerName + ",\n\n" +
                        "Your OTP for password reset is: " + otp + "\n\n" +
                        "This OTP will expire in 5 minutes.\n\n" +
                        "If you didn't request this, please contact support immediately.\n\n" +
                        "Best regards,\n" +
                        "Mohamed Zaher"
        );

        mailSender.send(message);
    }
}