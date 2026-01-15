package com.amaraltech.mail_sender.services;

import com.amaraltech.mail_sender.dtos.EmailDto;
import com.amaraltech.mail_sender.dtos.UserRegisterDto;
import com.amaraltech.mail_sender.entities.User;
import com.amaraltech.mail_sender.repositories.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private MailService mailService;

    public List<User> findAll() {
        return userRepository.findAll();
    }

    public User findById(UUID id) {
        return userRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("User with id " + id + " not found"));
    }

    public User save(UserRegisterDto dto) {
        User toSave = User.builder()
                .fullName(dto.fullName())
                .email(dto.email())
                .build();

        EmailDto emailDto = new EmailDto(
                dto.email(),
                "Obrigado por se cadastrar",
                "Obrigado.");
        mailService.sendMail(emailDto);

        return userRepository.save(toSave);
    }

}
