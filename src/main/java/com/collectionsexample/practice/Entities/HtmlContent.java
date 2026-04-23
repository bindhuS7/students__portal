package com.collectionsexample.practice.Entities;

import org.springframework.stereotype.Service;

@Service
public class HtmlContent {

    public String data(String otp){
        return "<div style='font-family: Arial, sans-serif; padding:20px;'>"
                + "<h2 style='color:#2E86C1;'>OTP Verification</h2>"
                + "<p>Dear User,</p>"
                + "<p>Your One-Time Password (OTP) is:</p>"
                + "<h1 style='color:#E74C3C; letter-spacing:5px;'>" + otp+ "</h1>"
                + "<p>This OTP is valid for <b>5 minutes</b>.</p>"
                + "<p>If you did not request this, please ignore this email.</p>"
                + "<br>"
                + "<p>Thanks,<br><b>Your Application Team</b></p>"
                + "</div>";
    }
}

