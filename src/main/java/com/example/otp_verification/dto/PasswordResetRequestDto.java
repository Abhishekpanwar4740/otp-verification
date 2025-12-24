package com.example.otp_verification.dto;

public class PasswordResetRequestDto {
    private String toNumber;
    private String userName;
    private String otp;

    public PasswordResetRequestDto() {
    }

    public PasswordResetRequestDto(String toNumber, String userName, String otp) {
        this.toNumber = toNumber;
        this.userName = userName;
        this.otp = otp;
    }

    public String getToNumber() {
        return toNumber;
    }

    public void setToNumber(String toNumber) {
        this.toNumber = toNumber;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getOtp() {
        return otp;
    }

    public void setOtp(String otp) {
        this.otp = otp;
    }
}
