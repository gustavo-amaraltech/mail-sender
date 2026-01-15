package com.amaraltech.mail_sender.services;

import com.amaraltech.mail_sender.dtos.EmailDto;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class MailService {

    private final JavaMailSender mailSender;

    @Value("${spring.mail.username}")
    private String sender;

    public MailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void sendMail(EmailDto email) {
        try{
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom(sender);
            message.setTo(email.to());
            message.setSubject(email.subject());
            message.setText(email.text());
            mailSender.send(message);
            log.info("Mail Sent");
        }catch(Exception e){
            log.error("Failed to send mail");
            log.error(e.getMessage());
        }
    }
}
