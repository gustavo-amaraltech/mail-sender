package com.amaraltech.mail_sender.dtos;

import jakarta.validation.constraints.NotEmpty;

public record UserRegisterDto(@NotEmpty String fullName, @NotEmpty String email) {
}
