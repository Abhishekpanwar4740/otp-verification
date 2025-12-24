package com.example.otp_verification.resource;

import com.example.otp_verification.dto.PasswordResetRequestDto;
import com.example.otp_verification.service.TwilioOtpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

@Component
public class TwilioOtpHandler {
    @Autowired
    private TwilioOtpService twilioOtpService;
    public Mono<ServerResponse> sendOtp(ServerRequest request) {
        return request.bodyToMono(PasswordResetRequestDto.class)
                .flatMap(twilioOtpService::sendOtp)
                .flatMap(response -> ServerResponse.status(HttpStatus.OK).bodyValue(response));
    }
    public Mono<ServerResponse> validateOtp(ServerRequest request) {
        return request.bodyToMono(PasswordResetRequestDto.class)
                .flatMap(dto->twilioOtpService.verifyOtp(dto.getUserName(), dto.getOtp()))
                .flatMap(response -> ServerResponse.status(HttpStatus.OK).bodyValue(response));
    }
}
