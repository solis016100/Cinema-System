/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package finallll;

import jakarta.mail.*;

/**
 *
 * @author User
 */
public class OTP {
    private String generatedOtp;
    
    public String generateOTP() {
        int otp = (int)(Math.random() * 900000) + 100000;
        return String.valueOf(otp);
    }
    
    public void sendOTP(String email, String otp) throws MessagingException {
        Message message = CinemaMail.newMessage(email);
        message.setSubject("APU Cinema OTP Verification");
        message.setText("Your OTP is: " + otp + "\nPlease do not share your OTP with anyone.");
        Transport.send(message);
    }
}
