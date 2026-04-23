package com.plataforma.afiliados.user.dto;

import com.plataforma.afiliados.user.domain.User;

import java.time.Instant;

public record UserResponse(
        Long id,
        Long telegramUserId,
        Long telegramChatId,
        boolean active,
        boolean consentGiven,
        Instant consentAt,
        Instant createdAt
) {
    public static UserResponse from(User user) {
        return new UserResponse(
                user.getId(),
                user.getTelegramUserId(),
                user.getTelegramChatId(),
                user.isActive(),
                user.isConsentGiven(),
                user.getConsentAt(),
                user.getCreatedAt()
        );
    }
}
