package com.plataforma.afiliados.messaging.dto;

import com.plataforma.afiliados.messaging.domain.MessageLog;

import java.time.Instant;

public record MessageLogResponse(
        Long id,
        Long userId,
        Long offerId,
        Instant sentAt,
        String status
) {
    public static MessageLogResponse from(MessageLog log) {
        return new MessageLogResponse(
                log.getId(),
                log.getUser().getId(),
                log.getOffer().getId(),
                log.getSentAt(),
                log.getStatus().name()
        );
    }
}
