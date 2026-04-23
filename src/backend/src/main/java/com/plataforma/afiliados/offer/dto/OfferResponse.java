package com.plataforma.afiliados.offer.dto;

import com.plataforma.afiliados.offer.domain.Offer;

import java.time.Instant;

public record OfferResponse(
        Long id,
        String title,
        String description,
        String affiliateLink,
        Instant createdAt
) {
    public static OfferResponse from(Offer offer) {
        return new OfferResponse(
                offer.getId(),
                offer.getTitle(),
                offer.getDescription(),
                offer.getAffiliateLink(),
                offer.getCreatedAt()
        );
    }
}
