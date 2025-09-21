package com.shubham.ecommerce.paymentService.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    public void sendEmail(String toEmail,String name,double amount,String orderId)
    {
        SimpleMailMessage message=new SimpleMailMessage();
        message.setTo(toEmail); // kisko bhejna h uska email
        message.setSubject("✅ Order Placed Successfully!!");

        message.setText("Hello "+name+" ,\n" +
                "\n" +
                "Your order has been placed successfully with Order ID: "+ orderId +". It will be delivered within 5–7 business days. You’ll receive a tracking update once it ships.\n" +
                "\n" +
                "Thank you for shopping with Shopify!\n" +
                "\n" +
                "Best regards,\n" +
                "Shopify Team");


        mailSender.send(message);
    }
}