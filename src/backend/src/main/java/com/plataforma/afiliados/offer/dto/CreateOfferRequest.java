package com.plataforma.afiliados.offer.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateOfferRequest(
        @NotBlank @Size(max = 255) String title,
        String description,
        @NotBlank @Size(max = 2048) String affiliateLink
) {}
