package com.amaraltech.mail_sender.dtos;

import com.amaraltech.mail_sender.entities.User;

public record EmailDto(
        String to,
        String subject,
        String text) {
}

