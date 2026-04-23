package com.plataforma.afiliados.messaging.dto;

import jakarta.validation.constraints.NotNull;

public record SendMessageRequest(
        @NotNull Long offerId
) {}
