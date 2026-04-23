package com.plataforma.afiliados.user.service;

import com.plataforma.afiliados.common.exception.ResourceNotFoundException;
import com.plataforma.afiliados.user.domain.User;
import com.plataforma.afiliados.user.dto.UserResponse;
import com.plataforma.afiliados.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    @Transactional(readOnly = true)
    public List<UserResponse> listActive() {
        return userRepository.findAllByActiveTrue().stream()
                .map(UserResponse::from)
                .toList();
    }

    @Transactional
    public UserResponse deactivate(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + id));
        user.setActive(false);
        return UserResponse.from(userRepository.save(user));
    }

    @Transactional
    public User registerFromTelegram(Long telegramUserId, Long telegramChatId) {
        return userRepository.findByTelegramUserId(telegramUserId).orElseGet(() -> {
            User user = new User();
            user.setTelegramUserId(telegramUserId);
            user.setTelegramChatId(telegramChatId);
            user.setConsentGiven(true);
            user.setConsentAt(Instant.now());
            user.setActive(true);
            return userRepository.save(user);
        });
    }

    @Transactional
    public void deactivateByTelegramUserId(Long telegramUserId) {
        userRepository.findByTelegramUserId(telegramUserId).ifPresent(user -> {
            user.setActive(false);
            userRepository.save(user);
        });
    }

    @Transactional(readOnly = true)
    public List<User> findAllActive() {
        return userRepository.findAllByActiveTrue();
    }
}
