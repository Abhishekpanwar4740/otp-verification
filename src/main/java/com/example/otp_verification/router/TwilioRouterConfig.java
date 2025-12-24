package com.example.otp_verification.router;

import com.example.otp_verification.resource.TwilioOtpHandler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.RouterFunctions;
import org.springframework.web.reactive.function.server.ServerResponse;

@Configuration
public class TwilioRouterConfig {
    @Autowired
    TwilioOtpHandler twilioOtpHandler;

    @Bean
    public RouterFunction<ServerResponse> routeTwilioOtp() {
        return RouterFunctions
                .route()
                .POST("/router/twilio/send-otp", twilioOtpHandler::sendOtp)
                .POST("/router/twilio/validate-otp", twilioOtpHandler::validateOtp)
                .build();
    }
}
