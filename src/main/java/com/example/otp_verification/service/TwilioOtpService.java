package com.example.otp_verification.service;

import com.example.otp_verification.config.TwilioConfig;
import com.example.otp_verification.dto.OtpStatus;
import com.example.otp_verification.dto.PasswordResetRequestDto;
import com.example.otp_verification.dto.PasswordResetResponseDto;
import com.twilio.rest.api.v2010.account.Message;
import com.twilio.type.PhoneNumber;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

@Service
public class TwilioOtpService {
    @Value("${twilio.from_phone_number}")
    private String fromNumber;
    @Autowired
    TwilioConfig twilioConfig;
    Map<String, String> otpStorage = new HashMap<>();
    public Mono<PasswordResetResponseDto> sendOtp(PasswordResetRequestDto resetRequestDto) {
        // Implementation for sending OTP via Twilio
        PasswordResetResponseDto passwordResetResponseDto = null;
        try {
            PhoneNumber to = new PhoneNumber(resetRequestDto.getToNumber());
            PhoneNumber from = new PhoneNumber(twilioConfig.getFromPhoneNumber());    // Your Twilio number
            String otp = generateOtp();
            String otpMessage = "Otp for " + resetRequestDto.getUserName() + " is " + otp;
            Message message = Message
                    .creator(to, from, otpMessage)
                    .create();
            passwordResetResponseDto = new PasswordResetResponseDto(otpMessage, OtpStatus.DELIVERED);
            otpStorage.put(resetRequestDto.getUserName(), otp);
        } catch (Exception e) {
            passwordResetResponseDto = new PasswordResetResponseDto("Failed to send OTP", OtpStatus.FAILED);
        }
        return Mono.just(passwordResetResponseDto);
    }
    public Mono<String> verifyOtp(String userName, String otp) {
        String storedOtp = otpStorage.get(userName);
        if (storedOtp != null && storedOtp.equals(otp)) {
            return Mono.just("OTP verified successfully");
        } else {
            return Mono.error(new IllegalArgumentException("Invalid OTP"));
        }
    }

    private String generateOtp() {
        return new DecimalFormat("000000").format(new Random().nextInt(999999));
    }
}
